package com.prakash.travel_expense_tracker.trip;

import com.prakash.travel_expense_tracker.category.ExpenseCategory;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TripDashboardDTO {

    private  int tripId;

    private String tripName;

    private  double budget;

    private double spent;

    private double remaining;

    private String status;

    private ExpenseCategory topCategory;

    private Map<ExpenseCategory,Double> categorySummary;

    private int totalExpenses;
}
