package com.example.workshop.repair;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record NewLine(
        @NotBlank @Size(max = 120) String text,
        @Min(1) @Max(100) int quantity,
        @NotNull @PositiveOrZero @Digits(integer = 6, fraction = 2) BigDecimal price) { }
