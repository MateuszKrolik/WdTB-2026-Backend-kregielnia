package pl.wsb.kregielnia.booking.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.kregielnia.booking.dto.BookingResponse;
import pl.wsb.kregielnia.booking.repository.BookingRepository;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class BookingService {

    private final BookingRepository bookings;

    public BookingService(BookingRepository bookings) {
        this.bookings = bookings;
    }

    public List<BookingResponse> all() {
        return bookings.findAll().stream().map(BookingResponse::from).toList();
    }

    public Optional<BookingResponse> byId(Long id) {
        return bookings.findById(id).map(BookingResponse::from);
    }
}