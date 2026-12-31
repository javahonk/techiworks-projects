package com.example.workshop.repair;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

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

    @OneToMany(mappedBy = "repair", cascade = CascadeType.PERSIST)
    @OrderBy("id")
    private List<WorkLine> lines = new ArrayList<>();

    protected Repair() { }   // for Hibernate

    Repair(NewRepair wanted, Instant receivedAt) {
        this.bike = wanted.bike();
        this.problem = wanted.problem();
        this.customer = wanted.customer();
        this.phone = wanted.phone();
        this.state = RepairState.RECEIVED;
        this.receivedAt = receivedAt;
    }

    void addLine(NewLine wanted) {
        lines.add(new WorkLine(this, wanted));
    }

    BigDecimal total() {
        return lines.stream().map(WorkLine::sum)
                .reduce(new BigDecimal("0.00"), BigDecimal::add);
    }

    Long getId() { return id; }
    String getBike() { return bike; }
    String getProblem() { return problem; }
    String getCustomer() { return customer; }
    String getPhone() { return phone; }
    RepairState getState() { return state; }
    Instant getReceivedAt() { return receivedAt; }
    List<WorkLine> getLines() { return List.copyOf(lines); }
}
