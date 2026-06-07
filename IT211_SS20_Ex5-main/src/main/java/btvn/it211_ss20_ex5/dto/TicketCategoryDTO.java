package btvn.it211_ss20_ex5.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TicketCategoryDTO {

    private Long id;

    private String concertName;

    private String ticketName;

    private Double price;

    private Integer remainingQuantity;
}