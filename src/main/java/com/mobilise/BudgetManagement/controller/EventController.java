package com.mobilise.BudgetManagement.controller;

import com.mobilise.BudgetManagement.dto.*;
import com.mobilise.BudgetManagement.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

    // Create Event
    @PostMapping
    public ResponseEntity<EventResDto> createEvent(@RequestBody EventReqDto eventDto) {
        EventResDto response = eventService.createEvent(eventDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Get Event by DB Id
    @GetMapping("/{eventId}")
    public ResponseEntity<EventResDto> getEventById(@PathVariable Long eventId) {

        return ResponseEntity.ok(
                eventService.getEventById(eventId)
        );
    }

    // Get Event by Event Code
    @GetMapping("/code/{eventCode}")
    public ResponseEntity<EventResDto> getEventByEventId(@PathVariable String eventCode) {

        return ResponseEntity.ok(
                eventService.getEventByEventId(eventCode)
        );
    }

    // Get All Events
    @GetMapping
    public ResponseEntity<List<EventResDto>> getAllEvents() {

        return ResponseEntity.ok(
                eventService.getAllEvents()
        );
    }

    // Get Events by Status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<EventResDto>> findAllEventsByStatus(@PathVariable Boolean status) {
        return ResponseEntity.ok(
                eventService.findAllEventsByStatus(status)
        );
    }

    // Update Event Budget
    // fetch the userId from the Authentication Object and then validate the current logged-in user is the original user who created this event?
    @PutMapping("/amount")
    public ResponseEntity<EventResDto> updateEventAmount(
            @RequestBody UpdateEventAmountDto updateAmountReqDto) {

        return ResponseEntity.ok(
                eventService.updateEventAmount(updateAmountReqDto)
        );
    }

    // Close Event
    // fetch the userId from the Authentication Object and then validate the current logged-in user is the original user who created this event?
    @PatchMapping("/{eventId}/user/close")
    public ResponseEntity<Boolean> closeEvent(@PathVariable Long eventId) {

        return ResponseEntity.ok(
                eventService.closeEvent(eventId)
        );
    }

    // only creator can add participants Add Participant
    // fetch the userId from the Authentication Object and then validate the current logged-in user is the original user who created this event?
    @PostMapping("/{eventId}/participants/{userId}")
    public ResponseEntity<EventResDto> addParticipant(
            @PathVariable Long eventId,
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                eventService.addParticipant(eventId, userId)
        );
    }

    // Remove Participant
    @DeleteMapping("/{eventId}/participants/{userId}")
    public ResponseEntity<Boolean> removeParticipant(
            @PathVariable Long eventId,
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                eventService.removeParticipant(eventId, userId)
        );
    }

    // Disable Participant Expense
    @PatchMapping("/{eventId}/participants/{userId}/disable-expense")
    public ResponseEntity<Boolean> disableParticipantExpense(
            @PathVariable Long eventId,
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                eventService.disableParticipantExpense(eventId, userId)
        );
    }

    // Enable Participant Expense
    @PatchMapping("/{eventId}/participants/{userId}/enable-expense")
    public ResponseEntity<Boolean> enableParticipantExpense(
            @PathVariable Long eventId,
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                eventService.enableParticipantExpense(eventId, userId)
        );
    }

    // Get Participants of Event
    @GetMapping("/{eventId}/participants")
    public ResponseEntity<List<UserResDto>> getParticipantsByEvent(
            @PathVariable Long eventId) {
        return ResponseEntity.ok(
                eventService.getParticipantsByEvent(eventId)
        );
    }
}
// MySql, Rest APi, spring boot