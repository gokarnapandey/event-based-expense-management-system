package com.mobilise.BudgetManagement.service;


import com.mobilise.BudgetManagement.dto.*;

import java.util.List;

public interface EventService {

    EventResDto createEvent(EventReqDto eventDto);

    EventResDto getEventById(Long eventId);

    EventResDto getEventByEventId(String eventId);

    List<EventResDto> getAllEvents();

    List<EventResDto> findAllEventsByStatus(Boolean status);

    EventResDto updateEventAmount(UpdateEventAmountDto updateAmountReqDto);

    Boolean closeEvent(Long eventId);

    EventResDto addParticipant(Long eventId, Long userId);

    Boolean removeParticipant(Long eventId, Long userId);

    Boolean disableParticipantExpense(Long eventId, Long userId);

    Boolean enableParticipantExpense(Long eventId, Long userId);

    List<UserResDto> getParticipantsByEvent(Long eventId);
}
