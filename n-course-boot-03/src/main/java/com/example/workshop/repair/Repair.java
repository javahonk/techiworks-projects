package com.example.workshop.repair;

public record Repair(long id, String bike, String problem, RepairState state) { }
