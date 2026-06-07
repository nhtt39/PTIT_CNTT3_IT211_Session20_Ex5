package btvn.it211_ss20_ex5.service;

import btvn.it211_ss20_ex5.client.QrGeneratorClient;
import btvn.it211_ss20_ex5.dto.*;
import btvn.it211_ss20_ex5.entity.*;
import btvn.it211_ss20_ex5.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final FanAccountRepository fanAccountRepository;
    private final TicketCategoryRepository ticketCategoryRepository;
    private final BookingOrderRepository bookingOrderRepository;
    private final BookingItemRepository bookingItemRepository;
    private final QrGeneratorClient qrGeneratorClient;

    public BookingResponse checkout(CheckoutRequest request) {
        FanAccount fan = getCurrentFan();

        List<TicketCategory> ticketCategories = request.getItems()
                .stream()
                .map(item -> ticketCategoryRepository.findById(item.getTicketCategoryId())
                        .orElseThrow(() -> new RuntimeException("Ticket category not found")))
                .toList();

        Double totalAmount = request.getItems()
                .stream()
                .mapToDouble(item -> {
                    TicketCategory ticket = ticketCategoryRepository.findById(item.getTicketCategoryId())
                            .orElseThrow(() -> new RuntimeException("Ticket category not found"));

                    if (ticket.getRemainingQuantity() < item.getQuantity()) {
                        throw new RuntimeException("Not enough ticket quantity");
                    }

                    return item.getQuantity() * ticket.getPrice();
                })
                .sum();

        BookingOrder order = BookingOrder.builder()
                .fan(fan)
                .totalAmount(totalAmount)
                .status(BookingStatus.PENDING_QR)
                .qrCodeUrl(null)
                .build();

        BookingOrder savedOrder = bookingOrderRepository.save(order);

        request.getItems()
                .stream()
                .forEach(item -> {
                    TicketCategory ticket = ticketCategoryRepository.findById(item.getTicketCategoryId())
                            .orElseThrow(() -> new RuntimeException("Ticket category not found"));

                    ticket.setRemainingQuantity(ticket.getRemainingQuantity() - item.getQuantity());
                    ticketCategoryRepository.save(ticket);

                    BookingItem bookingItem = BookingItem.builder()
                            .order(savedOrder)
                            .ticketCategory(ticket)
                            .quantity(item.getQuantity())
                            .subTotal(item.getQuantity() * ticket.getPrice())
                            .build();

                    bookingItemRepository.save(bookingItem);
                });

        try {
            QrResponse qrResponse = qrGeneratorClient.generateQr(
                    QrRequest.builder()
                            .orderId(savedOrder.getId())
                            .fanEmail(fan.getEmail())
                            .build()
            );

            savedOrder.setQrCodeUrl(qrResponse.getQrCodeUrl());
            savedOrder.setStatus(BookingStatus.SUCCESS);

        } catch (Exception e) {
            savedOrder.setQrCodeUrl(null);
            savedOrder.setStatus(BookingStatus.PENDING_QR);
        }

        BookingOrder finalOrder = bookingOrderRepository.save(savedOrder);

        return BookingResponse.builder()
                .orderId(finalOrder.getId())
                .totalAmount(finalOrder.getTotalAmount())
                .qrCodeUrl(finalOrder.getQrCodeUrl())
                .status(finalOrder.getStatus().name())
                .build();
    }

    private FanAccount getCurrentFan() {
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return fanAccountRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Fan not found"));
    }
}