package com.mobilise.BudgetManagement.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
//import jakarta.validation.constraints.Email;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.Pattern;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class OrgReqDto {

//    @NotBlank
    private String name;

//    @Email
    private String email;

//    @Pattern(regexp = "^[0-9]{10}$")
    private String mobileNumber;

    private String address;
}
