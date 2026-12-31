package com.example.workshop.staff;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/staff")
class StaffController {

    private final StaffRepository staff;
    private final PasswordEncoder encoder;

    StaffController(StaffRepository staff, PasswordEncoder encoder) {
        this.staff = staff;
        this.encoder = encoder;
    }

    @GetMapping
    List<Member> all() {
        return staff.findAll(Sort.by("username")).stream().map(Member::of).toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    Member add(@Valid @RequestBody NewStaffMember wanted) {
        if (staff.findByUsername(wanted.username()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "This name is taken");
        }
        return Member.of(staff.save(new StaffMember(wanted.username(),
                encoder.encode(wanted.password()), wanted.role())));
    }

    record Member(String username, StaffRole role) {
        static Member of(StaffMember m) {
            return new Member(m.getUsername(), m.getRole());
        }
    }
}
