package pl.wsb.kregielnia.booking.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.kregielnia.booking.entity.Booking;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1BookingRepositoryTest {

    @Autowired
    private BookingRepository bookings;

    @Test
    @DisplayName("P1 Jakie rezerwacje ma tor o podanym numerze? Od najwcześniejszego terminu.")
    void p1BookingsOfLane() {
        List<Booking> found = bookings.findByLane_LaneNumberOrderByStartAtAsc(1);

        assertThat(found).extracting(Booking::getStartAt).containsExactly(
                LocalDateTime.of(2026, 11, 7, 19, 0),
                LocalDateTime.of(2026, 11, 14, 18, 0));
    }
}
