package com.mobilise.BudgetManagement.service;

import com.mobilise.BudgetManagement.dto.UserReqDto;
import com.mobilise.BudgetManagement.dto.UserResDto;

import java.util.List;

public interface UserService {

    UserResDto onboardUser(UserReqDto userReqDto);

    UserResDto updateUser(Long userId, UserReqDto userReqDto);

    UserResDto getUserById(Long userId);

    UserResDto getUserByEmpId(String empId);

    List<UserResDto> getAllUsers();

    Boolean approveUser(Long userId);

    Boolean disableUser(Long userId);
}
