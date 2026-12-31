package com.example.workshop.repair;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

interface RepairRepository extends JpaRepository<Repair, Long> {

    List<Repair> findAllByOrderById();

    List<Repair> findByStateOrderById(RepairState state);

    @EntityGraph(attributePaths = "lines")
    Optional<Repair> findWithLinesById(long id);

    long countByStateNot(RepairState state);
}
