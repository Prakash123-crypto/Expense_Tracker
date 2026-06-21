package com.prakash.travel_expense_tracker.expense;


import com.prakash.travel_expense_tracker.trip.Trip;
import com.prakash.travel_expense_tracker.trip.TripRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final ExpenseRepo expenseRepo;

    private final TripRepo tripRepo;


    //getting all expenses
    public List<ExpenseResponseDTO> getAllExpenses(){

        return expenseRepo
                .findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    //get Expense by id
    public ExpenseResponseDTO getExpenseById(int id){

        Expense expense = expenseRepo.findById(id)
                            .orElseThrow(()-> new RuntimeException(
                                    "Expense Not found with Id"+id
                            ));
        return mapToResponseDTO(expense);
    }

    //create Expense
    public ExpenseResponseDTO createExpense(ExpenseRequestDTO dto){

        Trip trip = tripRepo.findById(
                            dto.getTripId()
                        ).orElseThrow(()->
                new RuntimeException("Trip Not Found with id "+dto.getTripId()));

        Expense expense = Expense.builder()
                                    .title(dto.getTitle())
                                    .amount(dto.getAmount())
                                    .expenseDate(dto.getExpenseDate())
                                    .trip(trip)
                                    .category(dto.getCategory())
                                    .build();

        Expense savedExpense = expenseRepo.save(expense);
        return mapToResponseDTO(savedExpense);
    }

    public ExpenseResponseDTO mapToResponseDTO(Expense expense){

        return ExpenseResponseDTO.builder()
                .id(expense.getId())
                .title(expense.getTitle())
                .amount(expense.getAmount())
                .expenseDate(expense.getExpenseDate())
                .tripId(expense.getTrip().getId())
                .tripName(expense.getTrip().getTripName())
                .category(expense.getCategory())
                .build();
    }

    //update existing response
    public ExpenseResponseDTO updateExpense(int id,ExpenseRequestDTO dto){

        Expense expense = expenseRepo.findById(id)
                                .orElseThrow(()->
                                        new RuntimeException(
                                                "Expense Not Found with id"+id
                                        ));

        Trip trip = tripRepo.findById(dto.getTripId())
                                .orElseThrow(()->new RuntimeException(
                                        "Trip Not found with Id "+dto.getTripId()
                                ));

        expense.setTitle(dto.getTitle());
        expense.setAmount(dto.getAmount());
        expense.setExpenseDate(dto.getExpenseDate());

        expense.setCategory(dto.getCategory());

        expense.setTrip(trip);

        Expense updatedExpense = expenseRepo.save(expense);

        return mapToResponseDTO(updatedExpense);
    }

    //delete expense
    public void deleteExpenseById(int id){

        Expense expense = expenseRepo.findById(id).orElseThrow(()->
                        new RuntimeException("Expense Not Found with id "+id));

        expenseRepo.delete(expense);
    }

}












