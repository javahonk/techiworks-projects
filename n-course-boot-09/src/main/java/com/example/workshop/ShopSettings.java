package com.example.workshop;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalTime;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties("shop")
public record ShopSettings(
        @NotBlank String name,
        @NotNull LocalTime opens,
        @NotNull LocalTime closes,
        @Min(1) int maxOpenRepairs) { }
