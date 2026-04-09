package com.mobilise.BudgetManagement.mappers;


import com.mobilise.BudgetManagement.dto.ExpenseReqDto;
import com.mobilise.BudgetManagement.dto.ExpenseResDto;
import com.mobilise.BudgetManagement.entities.Expense;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ExpenseMapper {

    @Mapping(source = "event.id", target = "eventId")
    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "user.name", target = "userName")
    ExpenseResDto toDto(Expense expense);

    Expense toEntity(ExpenseReqDto dto);
}