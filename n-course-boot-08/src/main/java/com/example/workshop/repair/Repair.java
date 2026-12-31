package com.example.workshop.repair;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.Instant;

@Entity
class Repair {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bike;
    private String problem;
    private String customer;
    private String phone;

    @Enumerated(EnumType.STRING)
    private RepairState state;

    private Instant receivedAt;

    protected Repair() { }   // for Hibernate

    Repair(NewRepair wanted, Instant receivedAt) {
        this.bike = wanted.bike();
        this.problem = wanted.problem();
        this.customer = wanted.customer();
        this.phone = wanted.phone();
        this.state = RepairState.RECEIVED;
        this.receivedAt = receivedAt;
    }

    Long getId() { return id; }
    String getBike() { return bike; }
    String getProblem() { return problem; }
    String getCustomer() { return customer; }
    String getPhone() { return phone; }
    RepairState getState() { return state; }
    Instant getReceivedAt() { return receivedAt; }
}
