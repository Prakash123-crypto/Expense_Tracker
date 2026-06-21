package com.prakash.travel_expense_tracker.trip;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BudgetStatusDTO {

    private int tripId;

    private String tripName;

    private double budget;

    private double spent;

    private double remaining;

    private String status;
}
