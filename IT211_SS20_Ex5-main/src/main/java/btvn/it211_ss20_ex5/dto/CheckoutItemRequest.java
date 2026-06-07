package btvn.it211_ss20_ex5.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CheckoutItemRequest {

    private Long ticketCategoryId;

    private Integer quantity;
}