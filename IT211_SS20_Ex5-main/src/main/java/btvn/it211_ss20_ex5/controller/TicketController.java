package btvn.it211_ss20_ex5.controller;

import btvn.it211_ss20_ex5.dto.TicketCategoryDTO;
import btvn.it211_ss20_ex5.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/concert/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    @GetMapping("/available")
    public ResponseEntity<Map<String, List<TicketCategoryDTO>>> getAvailableTickets() {
        return ResponseEntity.ok(ticketService.getAvailableTicketsGroupedByConcert());
    }
}