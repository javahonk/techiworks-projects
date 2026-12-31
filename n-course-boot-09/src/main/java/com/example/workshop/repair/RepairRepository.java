package com.example.workshop.repair;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

interface RepairRepository extends JpaRepository<Repair, Long> {

    List<Repair> findAllByOrderById();

    List<Repair> findByStateOrderById(RepairState state);

    long countByStateNot(RepairState state);
}
