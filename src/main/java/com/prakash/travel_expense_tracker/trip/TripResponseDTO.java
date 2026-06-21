package com.prakash.travel_expense_tracker.trip;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TripResponseDTO {

    private int id;

    private String tripName;

    private String destination;

    private LocalDate startDate;

    private LocalDate endDate;

    private double budget;
}
