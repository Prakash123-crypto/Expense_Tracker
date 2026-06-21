package com.prakash.travel_expense_tracker.trip;

import lombok.Data;

import java.time.LocalDate;

@Data
public class TripRequestDTO {

    private String tripName;

    private String destination;

    private LocalDate startDate;

    private LocalDate endDate;

    private double budget;

}
