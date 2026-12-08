package com.antonio.testedois.dtos;

import com.antonio.testedois.enums.StatusEnum;

public record OrderResultEvent(
        String orderId,
        StatusEnum status
) {
}
