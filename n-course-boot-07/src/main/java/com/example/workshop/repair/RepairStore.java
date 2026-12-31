package com.example.workshop.repair;

import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

@Repository
class RepairStore {

    private final JdbcClient jdbc;

    RepairStore(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    long insert(NewRepair wanted, Instant receivedAt) {
        var key = new GeneratedKeyHolder();
        jdbc.sql("""
                insert into repair (bike, problem, customer, phone, state, received_at)
                values (:bike, :problem, :customer, :phone, 'RECEIVED', :receivedAt)
                """)
                .param("bike", wanted.bike())
                .param("problem", wanted.problem())
                .param("customer", wanted.customer())
                .param("phone", wanted.phone())
                .param("receivedAt", receivedAt.atOffset(ZoneOffset.UTC))
                .update(key, "id");
        return key.getKeyAs(Long.class);
    }

    List<Repair> findAll() {
        return jdbc.sql("select * from repair order by id").query(Repair.class).list();
    }

    List<Repair> findByState(RepairState state) {
        return jdbc.sql("select * from repair where state = :state order by id")
                .param("state", state.name())
                .query(Repair.class).list();
    }

    Optional<Repair> findById(long id) {
        return jdbc.sql("select * from repair where id = :id")
                .param("id", id)
                .query(Repair.class).optional();
    }

    long countOpen() {
        return jdbc.sql("select count(*) from repair where state <> 'COLLECTED'")
                .query(Long.class).single();
    }
}
