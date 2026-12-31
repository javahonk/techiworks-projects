package com.example.workshop.repair;

import java.time.Instant;

public record RepairView(long id, String bike, String problem, String customer,
                         String phone, RepairState state, Instant receivedAt,
                         String pickupCode, long version) {

    static RepairView of(Repair r) {
        return new RepairView(r.getId(), r.getBike(), r.getProblem(), r.getCustomer(),
                r.getPhone(), r.getState(), r.getReceivedAt(), r.getPickupCode(), r.getVersion());
    }
}
