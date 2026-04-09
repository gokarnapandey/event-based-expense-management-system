package com.mobilise.BudgetManagement.controller;

import com.mobilise.BudgetManagement.dto.ExpenseReqDto;
import com.mobilise.BudgetManagement.dto.ExpenseResDto;
import com.mobilise.BudgetManagement.dto.UpdateExpenseAmountDto;
import com.mobilise.BudgetManagement.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;

    // Add Expense
    @PostMapping
    public ResponseEntity<ExpenseResDto> addExpense(@RequestBody ExpenseReqDto expenseReqDto) {

        ExpenseResDto response = expenseService.addExpense(expenseReqDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Update Expense Amount
    @PutMapping("/amount")
    public ResponseEntity<ExpenseResDto> updateExpenseAmount(
            @RequestBody UpdateExpenseAmountDto updateExpenseAmountDto) {

        return ResponseEntity.ok(
                expenseService.updateExpenseAmount(updateExpenseAmountDto)
        );
    }

    // Delete Expense
    @DeleteMapping("/{expenseId}/event/{eventId}/user/{userId}")
    public ResponseEntity<Boolean> deleteExpense(
            @PathVariable Long expenseId,
            @PathVariable Long eventId,
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                expenseService.deleteExpense(expenseId, eventId, userId)
        );
    }

    // Get Expense By Id
    @GetMapping("/{expenseId}")
    public ResponseEntity<ExpenseResDto> getExpenseById(@PathVariable Long expenseId) {

        return ResponseEntity.ok(
                expenseService.getExpenseById(expenseId)
        );
    }

    // Get Expenses By Event
    @GetMapping("/event/{eventId}")
    public ResponseEntity<List<ExpenseResDto>> getExpensesByEvent(@PathVariable Long eventId) {

        return ResponseEntity.ok(
                expenseService.getExpensesByEvent(eventId)
        );
    }

    // Get Expenses By User Id
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ExpenseResDto>> getExpensesByUser(@PathVariable Long userId) {

        return ResponseEntity.ok(
                expenseService.getExpensesByUser(userId)
        );
    }

    // Get Expenses By Employee Id
    @GetMapping("/emp/{empId}")
    public ResponseEntity<List<ExpenseResDto>> getExpensesByEmpId(@PathVariable String empId) {

        return ResponseEntity.ok(
                expenseService.getExpensesByEmpId(empId)
        );
    }


    @GetMapping("/event/{eventId}/empId/{empId}")
    public ResponseEntity<List<ExpenseResDto>> getAllExpensesByEmpInAnEvent(@PathVariable Long eventId, @PathVariable String empId){
        return ResponseEntity.ok(expenseService.getAllExpensesByEmpByEvent(eventId, empId));
    }
}
