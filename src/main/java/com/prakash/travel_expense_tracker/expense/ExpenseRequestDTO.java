package com.prakash.travel_expense_tracker.expense;


import com.prakash.travel_expense_tracker.category.ExpenseCategory;
import lombok.*;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExpenseRequestDTO {

    private String title;

    private double amount;

    private LocalDate expenseDate;

    private int tripId;

    private ExpenseCategory category;
}
