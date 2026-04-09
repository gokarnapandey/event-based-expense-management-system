package com.mobilise.BudgetManagement.serviceImpl;

import com.mobilise.BudgetManagement.dto.ExpenseReqDto;
import com.mobilise.BudgetManagement.dto.ExpenseResDto;
import com.mobilise.BudgetManagement.dto.UpdateExpenseAmountDto;
import com.mobilise.BudgetManagement.entities.*;
import com.mobilise.BudgetManagement.mappers.ExpenseMapper;
import com.mobilise.BudgetManagement.repository.*;
import com.mobilise.BudgetManagement.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
@Transactional
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final EventRepository eventRepository;
    private final UserRepository userRepository;
    private final EventParticipantRepository eventParticipantRepository;
    private final ExpenseMapper expenseMapper;

    @Override
    @Transactional
    public ExpenseResDto addExpense(ExpenseReqDto expenseReqDto) {

        Event event = eventRepository.findById(expenseReqDto.getEventId())
                .orElseThrow(() ->
                        new RuntimeException("Event not found with id: "
                                + expenseReqDto.getEventId()));

        if (!event.getStatus()) {
            throw new RuntimeException("Cannot add expense to a closed event");
        }

        User user = userRepository.findById(expenseReqDto.getUserId())
                .orElseThrow(() ->
                        new RuntimeException("User not found with id: "
                                + expenseReqDto.getUserId()));

        EventParticipant participant = eventParticipantRepository
                .findByEventIdAndUserId(event.getId(), user.getId())
                .orElseThrow(() ->
                        new RuntimeException("User is not a participant in this event"));

        if (!participant.getCanAddExpense()) {
            throw new RuntimeException("Participant is not allowed to add expenses");
        }

        BigDecimal expenseAmount = expenseReqDto.getAmount();

        if (expenseAmount.compareTo(event.getRemainingAmount()) > 0) {
            throw new RuntimeException("Expense exceeds remaining event budget");
        }

        Expense expense = expenseMapper.toEntity(expenseReqDto);

        expense.setExpenseCode(expenseCodeGenerator());
        expense.setEvent(event);
        expense.setUser(user);

        Expense savedExpense = expenseRepository.save(expense);

        // update event financial values
        event.setRemainingAmount(
                event.getRemainingAmount().subtract(expenseAmount));

        event.setTotalInvestedAmount(
                event.getTotalInvestedAmount().add(expenseAmount));

        eventRepository.save(event);

        return expenseMapper.toDto(savedExpense);
    }


    @Override
    @Transactional
    public ExpenseResDto updateExpenseAmount(UpdateExpenseAmountDto dto) {

        Expense expense = expenseRepository.findById(dto.getExpenseId())
                .orElseThrow(() ->
                        new RuntimeException("Expense not found with id: "
                                + dto.getExpenseId()));

        Event event = expense.getEvent();

        if (!event.getStatus()) {
            throw new RuntimeException("Cannot update expense for closed event");
        }

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() ->
                        new RuntimeException("User not found with id: "
                                + dto.getUserId()));

        EventParticipant participant = eventParticipantRepository
                .findByEventIdAndUserId(event.getId(), user.getId())
                .orElseThrow(() ->
                        new RuntimeException("User is not participant of this event"));

        if (!participant.getCanAddExpense()) {
            throw new RuntimeException("Participant cannot modify expenses");
        }

        BigDecimal oldAmount = expense.getAmount();
        BigDecimal newAmount = dto.getUpdatedAmount();

        BigDecimal difference = newAmount.subtract(oldAmount);

        BigDecimal updatedRemaining =
                event.getRemainingAmount().subtract(difference);

        if (updatedRemaining.compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("Updated expense exceeds remaining budget");
        }

        expense.setAmount(newAmount);

        event.setRemainingAmount(updatedRemaining);
        event.setTotalInvestedAmount(
                event.getTotalInvestedAmount().add(difference));

        expenseRepository.save(expense);
        eventRepository.save(event);

        return expenseMapper.toDto(expense);
    }

    @Override
    @Transactional
    public Boolean deleteExpense(Long expenseId, Long eventId, Long userId) {

        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() ->
                        new RuntimeException("Expense not found with id: " + expenseId));

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() ->
                        new RuntimeException("Event not found with id: " + eventId));

        if (!event.getStatus()) {
            throw new RuntimeException("Cannot delete expense from closed event");
        }

        if (!expense.getEvent().getId().equals(event.getId())) {
            throw new RuntimeException("Expense does not belong to the given event");
        }

        if (!expense.getUser().getId().equals(userId)) {
            throw new RuntimeException("Only the creator can delete this expense");
        }

        BigDecimal amount = expense.getAmount();

        // restore event financial state
        event.setRemainingAmount(
                event.getRemainingAmount().add(amount));

        event.setTotalInvestedAmount(
                event.getTotalInvestedAmount().subtract(amount));

        expenseRepository.delete(expense);

        eventRepository.save(event);

        return true;
    }

    @Override
    public ExpenseResDto getExpenseById(Long expenseId) {

        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() ->
                        new RuntimeException("Expense not found with id: " + expenseId));

        return expenseMapper.toDto(expense);
    }

    @Override
    public List<ExpenseResDto> getExpensesByEvent(Long eventId) {

        eventRepository.findById(eventId)
                .orElseThrow(() ->
                        new RuntimeException("Event not found with id: " + eventId));

        return expenseRepository.findAllByEventId(eventId)
                .stream()
                .map(expenseMapper::toDto)
                .toList();
    }

    @Override
    public List<ExpenseResDto> getExpensesByUser(Long userId) {

        userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found with id: " + userId));

        return expenseRepository.findAllByUserId(userId)
                .stream()
                .map(expenseMapper::toDto)
                .toList();
    }

    @Override
    public List<ExpenseResDto> getExpensesByEmpId(String empId) {

        User user = userRepository.findByEmpId(empId)
                .orElseThrow(() ->
                        new RuntimeException("User not found with empId: " + empId));

        return expenseRepository.findAllByUserId(user.getId())
                .stream()
                .map(expenseMapper::toDto)
                .toList();
    }

    @Override
    public List<ExpenseResDto> getAllExpensesByEmpByEvent(Long eventId, String empId) {

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() ->
                        new RuntimeException("Event not found with given Event Id: " + eventId));

        User user = userRepository.findByEmpId(empId)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found with given Emp Id: " + empId));

        List<Expense> expenses =
                expenseRepository.findByEventIdAndUserEmpId(eventId, empId);

        return expenses.stream()
                .map(expenseMapper::toDto)
                .toList();
    }


    private String expenseCodeGenerator() {

        String date = LocalDate.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd"));

        String time = LocalTime.now()
                .format(DateTimeFormatter.ofPattern("HHmmss"));

        int random = ThreadLocalRandom.current()
                .nextInt(100000, 999999);
        return "EXP-" + date + "-" + time + "-" + random;
    }
}
