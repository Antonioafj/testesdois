package com.antonio.testedois.dtos;

import com.antonio.testedois.enums.StatusEnum;

import java.time.LocalDateTime;

public record PatientTestRequestDTO(
        String patientId,
        String testCode,
        String priority,
        StatusEnum status,
        LocalDateTime createdAt
){
}
