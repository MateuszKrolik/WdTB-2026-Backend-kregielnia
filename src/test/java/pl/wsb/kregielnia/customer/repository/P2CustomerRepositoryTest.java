package pl.wsb.kregielnia.customer.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.kregielnia.booking.entity.BookingStatus;
import pl.wsb.kregielnia.customer.entity.Customer;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2CustomerRepositoryTest {

    @Autowired
    private CustomerRepository customers;

    @Test
    @DisplayName("P2 Którzy klienci mają co najmniej jedną rezerwację o podanym statusie? Każdy klient tylko raz.")
    void p2CustomersWithBookingStatus() {
        List<Customer> found = customers.findWithBookingStatus(BookingStatus.COMPLETED);

        assertThat(found).extracting(Customer::getFullName)
                .containsExactlyInAnyOrder("Katarzyna Lis", "Tomasz Wójcik");
    }
}
