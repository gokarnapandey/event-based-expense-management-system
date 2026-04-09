package com.mobilise.BudgetManagement.controller;

import com.mobilise.BudgetManagement.dto.UserReqDto;
import com.mobilise.BudgetManagement.dto.UserResDto;
import com.mobilise.BudgetManagement.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // Onboard User
    @PostMapping
    public ResponseEntity<UserResDto> onboardUser(@RequestBody UserReqDto userReqDto) {
        UserResDto response = userService.onboardUser(userReqDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Update User
    @PutMapping("/{userId}")
    public ResponseEntity<UserResDto> updateUser(
            @PathVariable Long userId,
            @RequestBody UserReqDto userReqDto) {

        return ResponseEntity.ok(
                userService.updateUser(userId, userReqDto)
        );
    }

    // Get User By Id
    @GetMapping("/{userId}")
    public ResponseEntity<UserResDto> getUserById(@PathVariable Long userId) {

        return ResponseEntity.ok(
                userService.getUserById(userId)
        );
    }

    // Get User By Employee Id
    @GetMapping("/emp/{empId}")
    public ResponseEntity<UserResDto> getUserByEmpId(@PathVariable String empId) {

        return ResponseEntity.ok(
                userService.getUserByEmpId(empId)
        );
    }

    // Get All Users
    @GetMapping
    public ResponseEntity<List<UserResDto>> getAllUsers() {

        return ResponseEntity.ok(
                userService.getAllUsers()
        );
    }

    // Approve User
    @PatchMapping("/{userId}/approve")
    public ResponseEntity<Boolean> approveUser(@PathVariable Long userId) {

        return ResponseEntity.ok(
                userService.approveUser(userId)
        );
    }

    // Disable User
    @PatchMapping("/{userId}/disable")
    public ResponseEntity<Boolean> disableUser(@PathVariable Long userId) {

        return ResponseEntity.ok(
                userService.disableUser(userId)
        );
    }
}
