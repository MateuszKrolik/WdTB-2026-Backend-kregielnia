package pl.wsb.kregielnia.booking.dto;

import pl.wsb.kregielnia.booking.entity.Booking;
import pl.wsb.kregielnia.booking.entity.BookingStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class BookingResponse {

    private final Long id;
    private final LocalDateTime startAt;
    private final Integer durationHours;
    private final Integer players;
    private final BookingStatus status;
    private final BigDecimal totalPrice;
    private final Integer laneNumber;
    private final String customerName;

    public BookingResponse(Long id, LocalDateTime startAt, Integer durationHours, Integer players,
                           BookingStatus status, BigDecimal totalPrice, Integer laneNumber, String customerName) {
        this.id = id;
        this.startAt = startAt;
        this.durationHours = durationHours;
        this.players = players;
        this.status = status;
        this.totalPrice = totalPrice;
        this.laneNumber = laneNumber;
        this.customerName = customerName;
    }

    public static BookingResponse from(Booking booking) {
        return new BookingResponse(booking.getId(), booking.getStartAt(), booking.getDurationHours(), booking.getPlayers(),
                booking.getStatus(), booking.getTotalPrice(), booking.getLane().getLaneNumber(),
                booking.getCustomer().getFullName());
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getStartAt() {
        return startAt;
    }

    public Integer getDurationHours() {
        return durationHours;
    }

    public Integer getPlayers() {
        return players;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public Integer getLaneNumber() {
        return laneNumber;
    }

    public String getCustomerName() {
        return customerName;
    }
}