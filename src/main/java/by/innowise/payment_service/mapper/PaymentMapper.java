package by.innowise.payment_service.mapper;

import by.innowise.payment_service.dto.CreatePaymentDto;
import by.innowise.payment_service.dto.PaymentDto;
import by.innowise.payment_service.model.Payment;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PaymentMapper {
    Payment toDocument(CreatePaymentDto dto);

    PaymentDto toDto(Payment payment);
}
