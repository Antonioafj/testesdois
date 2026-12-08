package com.antonio.testedois.dtos;

public record OrderRequest(
        String patientId,
        String testCode,
        String priority
) {
}
