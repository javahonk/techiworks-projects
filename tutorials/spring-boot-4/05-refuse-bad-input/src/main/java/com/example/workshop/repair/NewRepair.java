package com.example.workshop.repair;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record NewRepair(
        @NotBlank @Size(max = 80) String bike,
        @NotBlank @Size(max = 500) String problem,
        @NotBlank @Size(max = 80) String customer,
        @NotBlank @Pattern(regexp = "[+0-9 ()/-]{6,30}",
                message = "must be a phone number") String phone) { }
