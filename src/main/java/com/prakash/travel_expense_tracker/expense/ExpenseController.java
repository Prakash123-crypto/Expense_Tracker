package com.prakash.travel_expense_tracker.expense;


import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService service;

    @GetMapping
    public ResponseEntity<List<ExpenseResponseDTO>> getAllExpenses(){

        return ResponseEntity.ok(service.getAllExpenses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponseDTO> getExpenseById
            (@PathVariable int id){
        return ResponseEntity.ok(service.getExpenseById(id));
    }


    @PostMapping
    public ResponseEntity<ExpenseResponseDTO> createExpense(
            @RequestBody ExpenseRequestDTO dto){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.createExpense(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExpenseResponseDTO> updateExpense
                        (@PathVariable int id,@RequestBody ExpenseRequestDTO dto){
        return ResponseEntity.ok(service.updateExpense(id,dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteExpenseById(@PathVariable int id){
        service.deleteExpenseById(id);
        return ResponseEntity.ok("Expense Deleted successfully!");
    }

}
