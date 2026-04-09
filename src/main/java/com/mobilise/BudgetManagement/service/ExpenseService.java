package com.mobilise.BudgetManagement.service;

import com.mobilise.BudgetManagement.dto.ExpenseReqDto;
import com.mobilise.BudgetManagement.dto.ExpenseResDto;
import com.mobilise.BudgetManagement.dto.UpdateExpenseAmountDto;

import java.util.List;


public interface ExpenseService {

    ExpenseResDto addExpense(ExpenseReqDto expenseReqDto);

    ExpenseResDto updateExpenseAmount(UpdateExpenseAmountDto updateExpenseAmountDto);

    Boolean deleteExpense(Long expenseId, Long eventId, Long userId);

    ExpenseResDto getExpenseById(Long expenseId);

    List<ExpenseResDto> getExpensesByEvent(Long eventId);

    List<ExpenseResDto> getExpensesByUser(Long userId);

    List<ExpenseResDto> getExpensesByEmpId(String empId);

    // get all expenses by user in an event,

    List<ExpenseResDto> getAllExpensesByEmpByEvent(Long eventId, String empId);

}