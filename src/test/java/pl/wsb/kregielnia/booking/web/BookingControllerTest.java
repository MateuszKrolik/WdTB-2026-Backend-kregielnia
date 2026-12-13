package pl.wsb.kregielnia.booking.web;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import pl.wsb.kregielnia.booking.application.BookingService;
import pl.wsb.kregielnia.booking.dto.BookingResponse;
import pl.wsb.kregielnia.booking.entity.BookingStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class BookingControllerTest {

    private final BookingService service = mock(BookingService.class);
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new BookingController(service)).build();
    }

    @Test
    @DisplayName("GET /api/bookings zwraca listę rezerwacji jako DTO")
    void returnsBookingsAsDtos() throws Exception {
        when(service.all()).thenReturn(List.of(booking()));

        mockMvc.perform(get("/api/bookings"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(7))
                .andExpect(jsonPath("$[0].laneNumber").value(1))
                .andExpect(jsonPath("$[0].customerName").value("Marek Zieliński"));
    }

    @Test
    @DisplayName("GET /api/bookings/{id} zwraca pojedynczą rezerwację jako DTO")
    void returnsBookingByIdAsDto() throws Exception {
        when(service.byId(7L)).thenReturn(Optional.of(booking()));

        mockMvc.perform(get("/api/bookings/7"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(7))
                .andExpect(jsonPath("$.status").value("CONFIRMED"));
    }

    @Test
    @DisplayName("GET /api/bookings/{id} zwraca 404 dla nieistniejącej rezerwacji")
    void returnsNotFoundForMissingBooking() throws Exception {
        when(service.byId(999L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/bookings/999"))
                .andExpect(status().isNotFound());
    }

    private BookingResponse booking() {
        return new BookingResponse(7L, LocalDateTime.of(2026, 11, 14, 18, 0), 2, 4,
                BookingStatus.CONFIRMED, new BigDecimal("80.00"), 1, "Marek Zieliński");
    }
}