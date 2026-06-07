package btvn.it211_ss20_ex5.service;

import btvn.it211_ss20_ex5.dto.TicketCategoryDTO;
import btvn.it211_ss20_ex5.repository.TicketCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketCategoryRepository ticketCategoryRepository;

    public Map<String, List<TicketCategoryDTO>> getAvailableTicketsGroupedByConcert() {
        return ticketCategoryRepository.findAll()
                .stream()
                .filter(ticket -> ticket.getRemainingQuantity() > 0)
                .collect(Collectors.groupingBy(
                        ticket -> ticket.getConcert().getName(),
                        Collectors.mapping(
                                ticket -> TicketCategoryDTO.builder()
                                        .id(ticket.getId())
                                        .concertName(ticket.getConcert().getName())
                                        .ticketName(ticket.getName())
                                        .price(ticket.getPrice())
                                        .remainingQuantity(ticket.getRemainingQuantity())
                                        .build(),
                                Collectors.toList()
                        )
                ));
    }
}