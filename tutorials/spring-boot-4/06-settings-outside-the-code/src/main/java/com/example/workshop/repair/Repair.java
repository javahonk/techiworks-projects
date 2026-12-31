package com.example.workshop.repair;

import java.time.Instant;

public record Repair(long id, String bike, String problem, String customer,
                     String phone, RepairState state, Instant receivedAt) { }
