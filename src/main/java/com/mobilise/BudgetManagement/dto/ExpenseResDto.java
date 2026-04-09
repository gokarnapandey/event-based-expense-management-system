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
public class ExpenseResDto {

    private Long id;

    private String expenseCode;

    private String title;

    private String description;

    private BigDecimal amount;

    private Long eventId;

    private Long userId;

    private String userName;
}