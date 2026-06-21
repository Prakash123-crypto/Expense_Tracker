package com.prakash.travel_expense_tracker.expense;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExpenseRepo extends JpaRepository<Expense,Integer> {

    List<Expense> findByTripId(int tripId);
}
