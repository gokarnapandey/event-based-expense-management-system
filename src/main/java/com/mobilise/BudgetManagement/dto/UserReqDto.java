package com.mobilise.BudgetManagement.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserReqDto {

    private String empId;

    private String name;

    private String email;

    private String password;

    private String role;

    private String address;
}
