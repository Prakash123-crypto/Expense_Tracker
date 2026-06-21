package com.prakash.travel_expense_tracker.trip;

//import com.prakash.travel_expense_tracker.expense.Expence;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.prakash.travel_expense_tracker.expense.Expense;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Trip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String tripName;

    private String destination;

    private LocalDate startDate;

    private LocalDate endDate;

    private double budget;

    @JsonManagedReference
    @OneToMany(
            mappedBy = "trip"
//            cascade = CascadeType.ALL
    )
    private List<Expense> expenses;


}
