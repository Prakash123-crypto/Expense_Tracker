package com.prakash.travel_expense_tracker.expense;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.prakash.travel_expense_tracker.category.ExpenseCategory;
import com.prakash.travel_expense_tracker.trip.Trip;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String title;

    private double amount;

    private LocalDate expenseDate;

    @JsonManagedReference
    @ManyToOne
    @JoinColumn(name = "trip_id")
    private Trip trip;

    @Enumerated(EnumType.STRING)
    private ExpenseCategory category;


}
