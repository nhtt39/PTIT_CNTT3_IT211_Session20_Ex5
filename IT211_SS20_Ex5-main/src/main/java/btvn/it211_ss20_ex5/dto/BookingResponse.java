package btvn.it211_ss20_ex5.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingResponse {

    private Long orderId;

    private Double totalAmount;

    private String qrCodeUrl;

    private String status;
}