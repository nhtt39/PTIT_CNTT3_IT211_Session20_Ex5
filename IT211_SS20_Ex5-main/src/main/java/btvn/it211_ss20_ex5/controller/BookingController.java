package btvn.it211_ss20_ex5.controller;

import btvn.it211_ss20_ex5.dto.*;
import btvn.it211_ss20_ex5.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/concert/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping("/checkout")
    public ResponseEntity<BookingResponse> checkout(@RequestBody CheckoutRequest request) {
        return ResponseEntity.ok(bookingService.checkout(request));
    }
}