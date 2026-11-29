package pl.wsb.kregielnia.payment.repository;

import pl.wsb.kregielnia.payment.entity.PaymentMethod;

import java.math.BigDecimal;

public interface PaymentMethodSummary {
    PaymentMethod getMethod();

    Long getPayments();

    BigDecimal getTotal();
}
