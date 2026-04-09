package com.mobilise.BudgetManagement.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class EventResDto {

    private Long id;

    private String eventId;

    private String title;

    private String description;

    private BigDecimal amount;

    private BigDecimal totalInvestedAmount;

    private BigDecimal remainingAmount;

    private Boolean status;

    private Long creatorUserId;

    private String creatorName;
}