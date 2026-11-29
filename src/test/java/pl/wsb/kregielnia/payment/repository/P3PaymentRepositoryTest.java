package pl.wsb.kregielnia.payment.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.kregielnia.payment.entity.PaymentMethod;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

@DataJpaTest
class P3PaymentRepositoryTest {

    @Autowired
    private PaymentRepository payments;

    @Test
    @Sql("/sql/p3.sql")
    @DisplayName("P3 Jak klienci płacą? Wynik: metoda płatności, liczba płatności, suma kwot, od największej sumy.")
    void p3PaymentSummaryByMethod() {
        List<PaymentMethodSummary> rows = payments.summarizeByMethod();

        assertThat(rows)
                .extracting(PaymentMethodSummary::getMethod, PaymentMethodSummary::getPayments, PaymentMethodSummary::getTotal)
                .containsExactly(
                        tuple(PaymentMethod.CARD, 2L, new BigDecimal("120.00")),
                        tuple(PaymentMethod.CASH, 1L, new BigDecimal("80.00")),
                        tuple(PaymentMethod.BLIK, 1L, new BigDecimal("40.00")));
    }
}
