package com.prakash.travel_expense_tracker.exception;

public class TripNotFoundException extends RuntimeException
{
    public TripNotFoundException(String message){
        super(message);
    }
}
