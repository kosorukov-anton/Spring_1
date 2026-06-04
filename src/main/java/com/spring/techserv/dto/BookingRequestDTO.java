package com.spring.techserv.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

public record BookingRequestDTO(
    @Positive
    long idService,

    @NotNull
    String username,

    @NotNull
    @Future
    LocalDateTime time

){    }
