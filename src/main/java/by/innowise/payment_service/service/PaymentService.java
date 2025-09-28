package by.innowise.payment_service.service;

import by.innowise.payment_service.dto.CreatePaymentDto;
import by.innowise.payment_service.dto.PaymentDto;
import by.innowise.payment_service.mapper.PaymentMapper;
import by.innowise.payment_service.model.Payment;
import by.innowise.payment_service.model.PaymentStatus;
import by.innowise.payment_service.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final PaymentMapper paymentMapper;
    private final PaymentRepository paymentRepository;
    private final RandomNumberService randomNumberService;

    public PaymentDto createPayment(CreatePaymentDto createPaymentDto) {
        Payment payment = paymentMapper.toDocument(createPaymentDto);

        if (randomNumberService.getRandomNumber()[0] % 2 == 0) {
            payment.setStatus(PaymentStatus.SUCCESS);
        } else {
            payment.setStatus(PaymentStatus.FAILED);
        }

        payment.setTimestamp(LocalDateTime.now());

        return paymentMapper.toDto(paymentRepository.save(payment));
    }

    public Page<PaymentDto> getPaymentsByUserId(String userId, Pageable pageable) {
        return paymentRepository.findByUserId(userId, pageable)
                .map(paymentMapper::toDto);
    }

    public Page<PaymentDto> getPaymentsByOrderId(String orderId, Pageable pageable) {
        return paymentRepository.findByOrderId(orderId, pageable)
                .map(paymentMapper::toDto);
    }

    public Page<PaymentDto> getPaymentsByStatusIn(List<PaymentStatus> statuses, Pageable pageable) {
        return paymentRepository.findByStatusIn(statuses, pageable)
                .map(paymentMapper::toDto);
    }

    public Double getTotalAmountByTimestampBetween(LocalDateTime from, LocalDateTime to) {
        return paymentRepository.getTotalAmountByTimestampBetween(from, to);
    }
}
