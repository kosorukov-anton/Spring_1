package com.spring.techserv.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BookingCostResponseDTO(LocalDateTime time, BigDecimal cost) {
}
