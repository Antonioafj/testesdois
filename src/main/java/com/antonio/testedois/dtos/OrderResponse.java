package com.antonio.testedois.dtos;

import com.antonio.testedois.enums.StatusEnum;

import java.time.LocalDateTime;

public record OrderResponse(
        String patientId,
        String testCode,
        String priority,
        String orderId,
        StatusEnum status,
        LocalDateTime createdAt
) {
}
