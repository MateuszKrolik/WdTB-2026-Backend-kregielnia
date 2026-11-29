package pl.wsb.kregielnia.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.kregielnia.booking.entity.BookingStatus;
import pl.wsb.kregielnia.customer.entity.Customer;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    @Query("select distinct c from Booking b join b.customer c where b.status = :status")
    List<Customer> findWithBookingStatus(@Param("status") BookingStatus status);
}
