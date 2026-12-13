package pl.wsb.kregielnia.booking.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.kregielnia.booking.application.BookingService;
import pl.wsb.kregielnia.booking.dto.BookingResponse;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @GetMapping
    public List<BookingResponse> all() {
        return service.all();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookingResponse> byId(@PathVariable Long id) {
        return ResponseEntity.of(service.byId(id));
    }
}