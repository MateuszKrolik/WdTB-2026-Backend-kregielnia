package pl.wsb.kregielnia.payment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.kregielnia.payment.entity.Payment;

import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    @Query("select p.method as method, count(p) as payments, sum(p.amount) as total "
            + "from Payment p group by p.method order by sum(p.amount) desc")
    List<PaymentMethodSummary> summarizeByMethod();
}
