package com.mobilise.BudgetManagement.tool;

import com.mobilise.BudgetManagement.dto.EventReqDto;
import com.mobilise.BudgetManagement.dto.EventResDto;
import com.mobilise.BudgetManagement.dto.toolDto.ToolEventReqDTO;
import com.mobilise.BudgetManagement.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class EventServiceTool {

    private final EventService eventService;

    @Tool(name = "create_event", description = "Create a new event")
    public String createEvent(@ToolParam ToolEventReqDTO eventDto) {

        try {
            validate(eventDto);
            EventReqDto eventReqDto = new EventReqDto();
            eventReqDto.setTitle(eventDto.title());
            eventReqDto.setDescription(eventDto.description());

            BigDecimal amount = parseAmount(eventDto.amount());
            eventReqDto.setAmount(amount);

            eventReqDto.setCreatorUserId(1L);
            EventResDto createdEvent = eventService.createEvent(eventReqDto);
            return "Event '" + createdEvent.getTitle() +
                    "' created successfully with ID: " + createdEvent.getEventId();
        } catch (IllegalArgumentException e) {
            return "Invalid input: " + e.getMessage();
        } catch (Exception e) {
            return "Failed to create event due to system error. Please try again.";
        }
    }


// Utility Methods
    private BigDecimal parseAmount(String amount){
        BigDecimal finalAmount = new BigDecimal(amount);
        return finalAmount;
    }

    private void validate(ToolEventReqDTO dto) {
        if (dto.title() == null || dto.title().isBlank()) {
            throw new IllegalArgumentException("Title is required");
        }

        if (dto.amount() == null || dto.amount().isBlank()) {
            throw new IllegalArgumentException("Amount is required");
        }
    }
}
