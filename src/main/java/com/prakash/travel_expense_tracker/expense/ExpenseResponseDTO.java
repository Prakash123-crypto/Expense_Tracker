package com.prakash.travel_expense_tracker.expense;


import com.prakash.travel_expense_tracker.category.ExpenseCategory;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ExpenseResponseDTO {

    private int id;

    private String title;

    private double amount;

    private LocalDate expenseDate;

    private int tripId;

    private String tripName;

    private ExpenseCategory category;
}
