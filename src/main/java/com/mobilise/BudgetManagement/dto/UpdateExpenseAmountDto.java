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
public class UpdateExpenseAmountDto {

    private Long eventId;

    private Long expenseId;

    private Long userId;

    private BigDecimal updatedAmount;
}