package com.prakash.travel_expense_tracker.trip;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TripSummaryDTO {

    private int tripId;

    private String tripName;

    private double budget;

    private double totalSpent;

    private double remainingBudget;
}
