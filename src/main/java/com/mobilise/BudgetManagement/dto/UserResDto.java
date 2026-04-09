package com.mobilise.BudgetManagement.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserResDto {

    private Long id;

    private String empId;

    private String name;

    private String email;

    private String role;

    private String address;

    private Boolean status;

    private Boolean isApproved;
}