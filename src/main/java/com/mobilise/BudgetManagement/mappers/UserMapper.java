package com.mobilise.BudgetManagement.mappers;

import com.mobilise.BudgetManagement.dto.UserReqDto;
import com.mobilise.BudgetManagement.dto.UserResDto;
import com.mobilise.BudgetManagement.entities.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResDto toDto(User user);
    User toEntity(UserReqDto userReqDto);
}
