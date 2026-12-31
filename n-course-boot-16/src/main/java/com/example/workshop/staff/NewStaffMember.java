package com.example.workshop.staff;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record NewStaffMember(
        @NotNull @Pattern(regexp = "[a-z][a-z0-9.-]{2,39}",
                message = "3 to 40 small letters, digits, dots or hyphens") String username,
        @NotNull @Size(min = 12, max = 64) String password,
        @NotNull StaffRole role) {

    @Override
    public String toString() {
        return "NewStaffMember[username=" + username + ", role=" + role + "]";
    }
}
