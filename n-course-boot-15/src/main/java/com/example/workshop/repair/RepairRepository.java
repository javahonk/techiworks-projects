package com.example.workshop.repair;

import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

interface RepairRepository extends JpaRepository<Repair, Long>,
        JpaSpecificationExecutor<Repair> {

    @EntityGraph(attributePaths = "lines")
    Optional<Repair> findWithLinesById(long id);

    Optional<Repair> findByPickupCode(String pickupCode);

    long countByStateNot(RepairState state);
}
