package pl.wsb.kregielnia.payment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.kregielnia.payment.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
