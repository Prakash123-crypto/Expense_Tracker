package com.prakash.travel_expense_tracker.trip;


import com.prakash.travel_expense_tracker.category.ExpenseCategory;
import com.prakash.travel_expense_tracker.expense.Expense;
import com.prakash.travel_expense_tracker.expense.ExpenseRepo;
import com.prakash.travel_expense_tracker.expense.ExpenseResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TripService {

    private final TripRepo repo;

    private final ExpenseRepo expenseRepo;




    //create trips
    public TripResponseDTO createTrip(TripRequestDTO dto){
        Trip trip = Trip.builder()
                .tripName(dto.getTripName())
                .destination(dto.getDestination())
                .budget(dto.getBudget())
                .startDate(dto.getStartDate())
                .endDate(dto.getEndDate())
                .build();

        Trip savedTrip = repo.save(trip);
        return mapToResponseDto(savedTrip);
    }

    //creating mapping to responseDto
    public TripResponseDTO mapToResponseDto(Trip trip){
        return TripResponseDTO.builder()
                .tripName(trip.getTripName())
                .destination(trip.getDestination())
                .startDate(trip.getStartDate())
                .endDate(trip.getEndDate())
                .id(trip.getId())
                .budget(trip.getBudget())
                .build();
    }

    //get all trips
    public List<TripResponseDTO> getAllTrips(){

        return repo.findAll().stream().
                                map(this::mapToResponseDto)
                                .toList();
    }

    //get trip by ID
    public TripResponseDTO getTripById(int id){

        Trip trip = repo.findById(id)
                        .orElseThrow(()-> new RuntimeException("Trip Not Found with id "+id));
        return mapToResponseDto(trip);
    }

    //Update trip
    public TripResponseDTO updateTrip(int id, TripRequestDTO dto){

        Trip trip = repo.findById(id).orElseThrow(()->
                new RuntimeException("Trip Not Found with id "+id));

        trip.setTripName(dto.getTripName());
        trip.setBudget(dto.getBudget());
        trip.setDestination(dto.getDestination());
        trip.setStartDate(dto.getStartDate());
        trip.setEndDate(dto.getEndDate());

        Trip updatedTrip = repo.save(trip);
        return mapToResponseDto(updatedTrip);
    }

    public void deleteById(int id){
        repo.deleteById(id);
    }


    public TripSummaryDTO getTripSummary(int tripId){

        Trip trip = repo.findById(tripId).orElseThrow(()->
                new RuntimeException("Trip Not Found with ID "+tripId));

        List<Expense> expenses = expenseRepo.findByTripId(tripId);

        double totalSpent = 0;

//        for(Expense e:expenses){
//            totalSpent+=e.getAmount();
//        }


        totalSpent = expenses.stream().
                            mapToDouble(Expense::getAmount).sum();

        double remainingBudget = trip.getBudget()-totalSpent;

        return TripSummaryDTO.builder()
                            .tripId(trip.getId())
                            .tripName(trip.getTripName())
                            .budget(trip.getBudget())
                            .totalSpent(totalSpent)
                            .remainingBudget(remainingBudget)
                            .build();
    }

    //get expenses for a specific trip
    public List<ExpenseResponseDTO> getExpenseForTrip(int id){

        Trip trip = repo.findById(id).orElseThrow(()->
                new RuntimeException("Trip Not Found with ID "+id));


        List<ExpenseResponseDTO> response = new ArrayList<>();

        for(Expense expense: trip.getExpenses()){

            ExpenseResponseDTO dto =
                ExpenseResponseDTO.builder()
                        .id(expense.getId())
                        .title(expense.getTitle())
                        .amount(expense.getAmount())
                        .expenseDate(expense.getExpenseDate())
                        .tripId(trip.getId())
                        .tripName(trip.getTripName())
                        .build();

            response.add(dto);
        }



//        return trip.getExpenses().stream()
//                .map(expense -> ExpenseResponseDTO.builder()
//                        .id(expense.getId())
//                        .title(expense.getTitle())
//                        .amount(expense.getAmount())
//                        .expenseDate(expense.getExpenseDate())
//                        .tripId(trip.getId())
//                        .tripName(trip.getTripName())
//                        .build()
//                ).toList();
        return response;
    }


    //getting category summaru for different categories
    public Map<ExpenseCategory,Double> getCategorySummary(int tripId){

        Trip trip = repo.findById(tripId).orElseThrow(()->
                new RuntimeException("Trip Not Found with ID "+tripId));

        Map<ExpenseCategory,Double> summary = new HashMap<>();

        for(Expense expense : trip.getExpenses()){

            if(expense.getCategory() == null){
                continue;
            }

            ExpenseCategory category = expense.getCategory();

            summary.put(
                    category,summary.getOrDefault(category,0.0)
                    + expense.getAmount()
            );
        }

        return summary;

    }

    //getting budget status whether it was within or out of budget
    public BudgetStatusDTO getBudgetStatus(int tripId){

        Trip trip = repo.findById(tripId).orElseThrow(()->
                new RuntimeException("Trip Not Found with ID "+tripId));

        double totalSpent = 0;

        for(Expense expense : trip.getExpenses()){
            totalSpent+= expense.getAmount();
        }

        double remaining = trip.getBudget()-totalSpent;
        String status ;
        if(remaining<0){
            status = "OVER_BUDGET";
        }else{
            status = "WITHIN_BUDGET";
        }
        return BudgetStatusDTO.builder()
                .tripId(trip.getId())
                .tripName(trip.getTripName())
                .budget(trip.getBudget())
                .spent(totalSpent)
                .remaining(remaining)
                .status(status)
                .build();
    }

    //getting the top money spent on category
    public TopCategoryDTO getTopCategory(int tripId){

        Trip trip = repo.findById(tripId).orElseThrow(()->
                new RuntimeException("Trip Not Found with ID"+tripId));

        Map<ExpenseCategory,Double> summary  = new HashMap<>();

        for(Expense e : trip.getExpenses()){
            if(e.getCategory()==null)continue;

            ExpenseCategory expenseCategory =
                    e.getCategory();
            summary.put(expenseCategory, summary.getOrDefault(expenseCategory,0.0)+
                    e.getAmount());

        }

        ExpenseCategory topCategory = null;

        double maxAmt = 0;

        for(Map.Entry<ExpenseCategory,Double> e: summary.entrySet()){
            if(e.getValue()>maxAmt){
                maxAmt = e.getValue();
                topCategory = e.getKey();
            }
        }
        return TopCategoryDTO.builder()
                .category(topCategory)
                .amount(maxAmt)
                .build();
    }

    //Dashboard where all the things will be visible
    public TripDashboardDTO getDashboard(int tripId){

        Trip trip = repo.findById(tripId).orElseThrow(()->new RuntimeException("Trip Not found with ID"+tripId));

        BudgetStatusDTO budgetStatus = getBudgetStatus(tripId);

        TopCategoryDTO topCategory = getTopCategory(tripId);

        Map<ExpenseCategory,Double> summary = getCategorySummary(tripId);

        return TripDashboardDTO.builder()
                .tripId(trip.getId())
                .tripName(trip.getTripName())
                .budget(trip.getBudget())
                .spent(budgetStatus.getSpent())
                .remaining(budgetStatus.getRemaining())
                .status(budgetStatus.getStatus())
                .topCategory(topCategory.getCategory())
                .categorySummary(summary)
                .totalExpenses(trip.getExpenses().size())
                .build();
    }

}
