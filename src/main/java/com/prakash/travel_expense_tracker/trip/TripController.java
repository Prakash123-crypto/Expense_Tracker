package com.prakash.travel_expense_tracker.trip;

import com.prakash.travel_expense_tracker.category.ExpenseCategory;
import com.prakash.travel_expense_tracker.expense.ExpenseResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/trips")
@RequiredArgsConstructor
public class TripController {

    private final TripService service;


    @GetMapping
    public ResponseEntity<List<TripResponseDTO>> getAllTrips(){

        return ResponseEntity.status(HttpStatus.OK).body(service.getAllTrips());
    }


    @PostMapping
    public ResponseEntity<TripResponseDTO> createTrip(@RequestBody TripRequestDTO dto){

        return ResponseEntity.ok(service.createTrip(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TripResponseDTO> getTripById(@PathVariable int id){

        return ResponseEntity.ok(service.getTripById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TripResponseDTO> updateTrip(@PathVariable int id,
                                                      @RequestBody TripRequestDTO dto){
        return ResponseEntity.ok(service.updateTrip(id,dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteById(@PathVariable int id){
        service.deleteById(id);
        return ResponseEntity.ok("Deleted Successfully.");
    }

    @GetMapping("/{id}/summary")
    public ResponseEntity<TripSummaryDTO> getTripSummary(@PathVariable int id){

        return ResponseEntity.ok(service.getTripSummary(id));
    }

    @GetMapping("/{id}/expenses")
    public ResponseEntity<List<ExpenseResponseDTO>> getExpensesForTrip(@PathVariable int id){
        return ResponseEntity.ok(service.getExpenseForTrip(id));
    }

    @GetMapping("/{id}/category-summary")
    public ResponseEntity<Map<ExpenseCategory,Double>> getCategorySummary(
                            @PathVariable int id){
        return ResponseEntity.ok(service.getCategorySummary(id));
    }

    @GetMapping("/{id}/budget-status")
    public ResponseEntity<BudgetStatusDTO> getBudgetStatus(@PathVariable int id){
        return ResponseEntity.ok(service.getBudgetStatus(id));
    }

    @GetMapping("/{id}/top-category")
    public ResponseEntity<TopCategoryDTO> getTopCategory(@PathVariable int id){
        return ResponseEntity.ok(service.getTopCategory(id));
    }

    @GetMapping("/{id}/dashboard")
    public ResponseEntity<TripDashboardDTO> getDashboard(@PathVariable int id){
        return ResponseEntity.ok(service.getDashboard(id));
    }


}
