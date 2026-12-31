package com.example.workshop.repair;

import jakarta.validation.constraints.NotNull;

public record NewState(@NotNull RepairState state, @NotNull Long version) { }
