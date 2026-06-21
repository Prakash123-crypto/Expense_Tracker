package com.prakash.travel_expense_tracker.view;

import com.prakash.travel_expense_tracker.category.ExpenseCategory;
import com.prakash.travel_expense_tracker.expense.ExpenseRequestDTO;
import com.prakash.travel_expense_tracker.expense.ExpenseResponseDTO;
import com.prakash.travel_expense_tracker.expense.ExpenseService;
import com.prakash.travel_expense_tracker.trip.TripRequestDTO;
import com.prakash.travel_expense_tracker.trip.TripResponseDTO;
import com.prakash.travel_expense_tracker.trip.TripService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/view")
public class DashboardViewController {

    private final TripService service;

    private final ExpenseService expenseService;

    @GetMapping("/dashboard/{id}")
    public String dashboard(
            @PathVariable int id,
            Model model){

        model.addAttribute(
                "dashboard",
                service.getDashboard(id)
        );

        return "dashboard";
    }

    @GetMapping("/trips")
    public String getTrips(
            Model model){

        model.addAttribute(
                "trips",
                service.getAllTrips()
        );

        return "trips";
    }

    @GetMapping("/trips/{id}/expenses")
    public String expenses(
            @PathVariable int id,
            Model model){

        model.addAttribute(
                "expenses",
                service.getExpenseForTrip(id)
        );

        model.addAttribute(
                "tripId",
                id
        );

        return "expenses";
    }

    @GetMapping("/trips/add")
    public String showAddTripForm(
            Model model){

        model.addAttribute(
                "trip",
                new TripRequestDTO()
        );

        return "add-trip";
    }

    @PostMapping("/trips/add")
    public String createTrip(
            @ModelAttribute("trip")
            TripRequestDTO dto){

        service.createTrip(dto);

        return "redirect:/view/trips";
    }

    @GetMapping("/trips/edit/{id}")
    public String showEditTripForm(
            @PathVariable int id,
            Model model){

        TripResponseDTO trip =
                service.getTripById(id);

        model.addAttribute(
                "trip",
                trip
        );

        return "edit-trip";
    }

    @PostMapping("/trips/update/{id}")
    public String updateTrip(
            @PathVariable int id,
            @ModelAttribute TripRequestDTO dto){

        service.updateTrip(id, dto);

        return "redirect:/view/trips";
    }

    @GetMapping("/trips/delete/{id}")
    public String deleteTrip(
            @PathVariable int id){

        service.deleteById(id);

        return "redirect:/view/trips";
    }


    @GetMapping("/expenses/add/{tripId}")
    public String showAddExpenseForm(
            @PathVariable int tripId,
            Model model){

        ExpenseRequestDTO dto =
                new ExpenseRequestDTO();

        dto.setTripId(tripId);

        model.addAttribute(
                "expense",
                dto
        );

        model.addAttribute(
                "categories",
                ExpenseCategory.values()
        );

        return "add-expense";
    }

    @PostMapping("/expenses/add")
    public String createExpense(
            @ModelAttribute("expense")
            ExpenseRequestDTO dto){

        expenseService.createExpense(dto);

        return "redirect:/view/trips/"
                + dto.getTripId()
                + "/expenses";
    }

    @GetMapping("/expenses/edit/{id}")
    public String showEditExpenseForm(
            @PathVariable int id,
            Model model){

        ExpenseResponseDTO expense =
                expenseService.getExpenseById(id);

        model.addAttribute(
                "expense",
                expense
        );

        model.addAttribute(
                "categories",
                ExpenseCategory.values()
        );

        return "edit-expense";
    }

    @PostMapping("/expenses/update/{id}")
    public String updateExpense(
            @PathVariable int id,
            @ModelAttribute ExpenseRequestDTO dto){

        expenseService.updateExpense(id,dto);

        return "redirect:/view/trips/"
                + dto.getTripId()
                + "/expenses";
    }

    @GetMapping("/expenses/delete/{id}")
    public String deleteExpense(
            @PathVariable int id){

        ExpenseResponseDTO expense =
                expenseService.getExpenseById(id);

        int tripId =
                expense.getTripId();

        expenseService.deleteExpenseById(id);

        return "redirect:/view/trips/"
                + tripId
                + "/expenses";
    }


}
