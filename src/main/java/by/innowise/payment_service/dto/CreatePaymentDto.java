package by.innowise.payment_service.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CreatePaymentDto(
        @NotNull(message = "Order id is required")
        String orderId,

        @NotNull(message = "User id is required")
        String userId,

        @NotNull(message = "Payment amount is required")
        @DecimalMin(value = "0.01", message = "Item price must be at least 0.01")
        @DecimalMax(value = "1000000.00", message = "Item price must be at most 1000000.00")
        @Digits(integer = 8, fraction = 2, message = "Item price must have 2 decimal places")
        BigDecimal paymentAmount
) {
}
