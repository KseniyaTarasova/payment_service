package by.innowise.payment_service.repository;

import by.innowise.payment_service.model.Payment;
import by.innowise.payment_service.model.PaymentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PaymentRepository extends MongoRepository<Payment, String> {
    Page<Payment> findByOrderId(String orderId, Pageable pageable);

    Page<Payment> findByUserId(String userId, Pageable pageable);

    Page<Payment> findByStatusIn(List<PaymentStatus> statuses, Pageable pageable);

    @Aggregation(pipeline = {
            "{ $match: { timestamp: { $gte: ?0, $lte: ?1 } } }",
            "{ $group: { _id: null, totalAmount: { $sum: '$paymentAmount' } } }"
    })
    Double getTotalAmountByTimestampBetween(LocalDateTime from, LocalDateTime to);
}
