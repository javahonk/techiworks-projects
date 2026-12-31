package com.example.workshop.repair;

public class WorkshopFullException extends RuntimeException {

    public WorkshopFullException(int limit) {
        super("The workshop is full. Limit: " + limit);
    }
}
