package com.mobilise.BudgetManagement.serviceImpl;

import com.mobilise.BudgetManagement.dto.EventReqDto;
import com.mobilise.BudgetManagement.dto.EventResDto;
import com.mobilise.BudgetManagement.dto.UpdateEventAmountDto;
import com.mobilise.BudgetManagement.dto.UserResDto;
import com.mobilise.BudgetManagement.entities.Event;
import com.mobilise.BudgetManagement.entities.EventParticipant;
import com.mobilise.BudgetManagement.entities.EventSequence;
import com.mobilise.BudgetManagement.entities.User;
import com.mobilise.BudgetManagement.mappers.EventMapper;
import com.mobilise.BudgetManagement.mappers.UserMapper;
import com.mobilise.BudgetManagement.repository.EventParticipantRepository;
import com.mobilise.BudgetManagement.repository.EventRepository;
import com.mobilise.BudgetManagement.repository.EventSequenceRepository;
import com.mobilise.BudgetManagement.repository.UserRepository;
import com.mobilise.BudgetManagement.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;
    private final UserRepository userRepository;
    private final EventParticipantRepository participantRepository;
    private final EventMapper eventMapper;
    private final EventSequenceRepository eventSequenceRepository;
    private final UserMapper userMapper;

    @Override
    @Transactional
    public EventResDto createEvent(EventReqDto eventDto) {
        // 1. Fetch creator
        User creator = userRepository.findById(eventDto.getCreatorUserId())
                .orElseThrow(() ->
                        new RuntimeException("Creator not found with id: "
                                + eventDto.getCreatorUserId()));

        // 2. Business validations
        if (!creator.getStatus()) {
            throw new RuntimeException("User is disabled");
        }

        if (!creator.getIsApproved()) {
            throw new RuntimeException("User is not approved");
        }

        // 3. Map DTO → Entity
        Event event = eventMapper.toEntity(eventDto);

        // 4. Generate event code
        event.setEventId(eventCodeGenerator(eventSequenceRepository));

        // 5. Initialize system fields
        event.setCreator(creator);
        event.setTotalInvestedAmount(BigDecimal.ZERO);
        event.setRemainingAmount(eventDto.getAmount());
        event.setStatus(true);

        // 6. Create participant
        EventParticipant participant = new EventParticipant();
        participant.setUser(creator);
        participant.setEvent(event);
        participant.setCanAddExpense(true);

        // 7. Attach participant to event
        event.getParticipants().add(participant);

        // 8. Save event (participant saved automatically)
        Event savedEvent = eventRepository.save(event);
        return eventMapper.toDto(savedEvent);
    }

    @Override
    public EventResDto getEventById(Long eventId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() ->
                        new RuntimeException("Event not found with id: " + eventId));
        return eventMapper.toDto(event);
    }

    @Override
    public EventResDto getEventByEventId(String eventId) {
        Event event = eventRepository.findByEventId(eventId)
                .orElseThrow(() ->
                        new RuntimeException("Event not found with eventId: " + eventId));
        return eventMapper.toDto(event);
    }

    @Override
    public List<EventResDto> getAllEvents() {
        return eventRepository.findAll()
                .stream()
                .map(eventMapper::toDto)
                .toList();
    }

    @Override
    public List<EventResDto> findAllEventsByStatus(Boolean status) {
        return eventRepository.findAllByStatus(status)
                .stream()
                .map(eventMapper::toDto)
                .toList();
    }


    @Override
    @Transactional
    public EventResDto updateEventAmount(UpdateEventAmountDto updateAmountReqDto) {
        Event event = eventRepository.findById(updateAmountReqDto.getEventId())
                .orElseThrow(() ->
                        new RuntimeException("Event not found with id: "
                                + updateAmountReqDto.getEventId()));

        if (!event.getStatus()) {
            throw new RuntimeException("Cannot update budget of a closed event");
        }

//        User user = userRepository.findById(updateAmountReqDto.getCreatorId())
//                .orElseThrow(() -> new RuntimeException("User not found with given user Id: "+updateAmountReqDto.getCreatorId()));
//
//        if(!event.getCreator().getId().equals(updateAmountReqDto.getCreatorId()))
//            throw new RuntimeException("Cannot update the event amount since you are not the creator");

        BigDecimal newAmount = updateAmountReqDto.getUpdatedAmount();

        if (newAmount.compareTo(event.getTotalInvestedAmount()) < 0) {
            throw new RuntimeException(
                    "Updated amount cannot be less than total invested amount");
        }

        // Update event amount
        event.setAmount(newAmount);
        // Recalculate remaining amount
        BigDecimal remaining =
                newAmount.subtract(event.getTotalInvestedAmount());
        event.setRemainingAmount(remaining);
        Event updatedEvent = eventRepository.save(event);
        return eventMapper.toDto(updatedEvent);
    }

    @Override
    @Transactional
    public Boolean closeEvent(Long eventId) {

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() ->
                        new RuntimeException("Event not found with id: " + eventId));

        if (!event.getStatus()) {
            throw new RuntimeException("Event is already closed");
        }

//        User user = userRepository.findById(userId)
//                        .orElseThrow(() -> new RuntimeException("User not found with given userId: "+userId));
//
//        if(!event.getCreator().getId().equals(userId))
//            throw new RuntimeException("You have not rights to close this event");

        event.setStatus(false);
        eventRepository.save(event);
        return true;
    }

    @Override
    @Transactional
    public EventResDto addParticipant(Long eventId, Long userId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() ->
                        new RuntimeException("Event not found with id: " + eventId));
        if (!event.getStatus()) {
            throw new RuntimeException("Cannot add participant to a closed event");
        }
        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found with id: " + userId));
//        if (!user.getOrganization().getId()
//                .equals(event.getOrganization().getId())) {
//            throw new RuntimeException(
//                    "User does not belong to the same organization as the event");
//        }

        boolean exists = participantRepository
                .existsByEventIdAndUserId(eventId, userId);

        if (exists) {
            throw new RuntimeException("User is already a participant in this event");
        }
        EventParticipant participant = new EventParticipant();
        participant.setEvent(event);
        participant.setUser(user);
        participant.setCanAddExpense(true);
        participantRepository.save(participant);
        return eventMapper.toDto(event);
    }

    @Override
    @Transactional
    public Boolean removeParticipant(Long eventId, Long userId) {

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() ->
                        new RuntimeException("Event not found with id: " + eventId));

        if (!event.getStatus()) {
            throw new RuntimeException("Cannot remove participant from a closed event");
        }

        if (event.getCreator().getId().equals(userId)) {
            throw new RuntimeException("Event creator cannot be removed");
        }

        EventParticipant participant = participantRepository
                .findByEventIdAndUserId(eventId, userId)
                .orElseThrow(() ->
                        new RuntimeException("Participant not found in this event"));
        participantRepository.delete(participant);
        return true;
    }

    @Override
    @Transactional
    public Boolean disableParticipantExpense(Long eventId, Long userId) {

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() ->
                        new RuntimeException("Event not found with id: " + eventId));

        if (!event.getStatus()) {
            throw new RuntimeException("Cannot modify participants in a closed event");
        }

        EventParticipant participant = participantRepository
                .findByEventIdAndUserId(eventId, userId)
                .orElseThrow(() ->
                        new RuntimeException("Participant not found in this event"));

        if (!participant.getCanAddExpense()) {
            throw new RuntimeException("Participant expense permission already disabled");
        }
        participant.setCanAddExpense(false);
        participantRepository.save(participant);

        return true;
    }

    @Override
    @Transactional
    public Boolean enableParticipantExpense(Long eventId, Long userId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() ->
                        new RuntimeException("Event not found with id: " + eventId));

        if (!event.getStatus()) {
            throw new RuntimeException("Cannot modify participants in a closed event");
        }
        EventParticipant participant = participantRepository
                .findByEventIdAndUserId(eventId, userId)
                .orElseThrow(() ->
                        new RuntimeException("Participant not found in this event"));
        if (participant.getCanAddExpense()) {
            throw new RuntimeException("Participant already has expense permission");
        }
        participant.setCanAddExpense(true);
        participantRepository.save(participant);
        return true;
    }

    @Override
    public List<UserResDto> getParticipantsByEvent(Long eventId) {
        eventRepository.findById(eventId)
                .orElseThrow(() ->
                        new RuntimeException("Event not found with id: " + eventId));

        return participantRepository.findAllByEventId(eventId)
                .stream()
                .map(EventParticipant::getUser)
                .map(userMapper::toDto)
                .toList();
    }

    private String eventCodeGenerator(EventSequenceRepository eventSequenceRepository) {

        String today = LocalDate.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd"));

        EventSequence sequence = eventSequenceRepository
                .findByDateForUpdate(today)
                .orElseGet(() -> {
                    EventSequence newSeq = new EventSequence();
                    newSeq.setEventDate(today);
                    newSeq.setCounter(0);
                    return newSeq;
                });

        int nextCounter = sequence.getCounter() + 1;
        sequence.setCounter(nextCounter);

        eventSequenceRepository.save(sequence);

        return "EVT" + today + "-" + String.format("%03d", nextCounter);
    }
}
