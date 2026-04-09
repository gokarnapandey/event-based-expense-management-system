package com.mobilise.BudgetManagement.mappers;


import com.mobilise.BudgetManagement.dto.EventReqDto;
import com.mobilise.BudgetManagement.dto.EventResDto;
import com.mobilise.BudgetManagement.entities.Event;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EventMapper {
    Event toEntity(EventReqDto dto);

    @Mapping(source = "creator.id", target = "creatorUserId")
    @Mapping(source = "creator.name", target = "creatorName")
    EventResDto toDto(Event event);
}
