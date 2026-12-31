package com.example.workshop.repair;

import org.springframework.data.jpa.domain.Specification;

final class RepairSearch {

    private RepairSearch() { }

    static Specification<Repair> hasState(RepairState state) {
        return (repair, query, cb) -> state == null
                ? cb.conjunction()
                : cb.equal(repair.get("state"), state);
    }

    static Specification<Repair> mentions(String text) {
        if (text == null || text.isBlank()) {
            return (repair, query, cb) -> cb.conjunction();
        }
        String pattern = "%" + text.strip().toLowerCase()
                .replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_") + "%";
        return (repair, query, cb) -> cb.or(
                cb.like(cb.lower(repair.get("bike")), pattern, '\\'),
                cb.like(cb.lower(repair.get("customer")), pattern, '\\'));
    }
}
