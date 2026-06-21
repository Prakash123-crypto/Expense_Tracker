package com.prakash.travel_expense_tracker.trip;


import com.prakash.travel_expense_tracker.category.ExpenseCategory;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TopCategoryDTO {

    private ExpenseCategory category;

    private double amount;

}
