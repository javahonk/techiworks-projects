package com.example.workshop.repair;

public class RepairNotFoundException extends RuntimeException {

    public RepairNotFoundException(long id) {
        super("There is no repair with the number " + id);
    }
}
