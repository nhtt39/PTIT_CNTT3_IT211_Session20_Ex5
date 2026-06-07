package btvn.it211_ss20_ex5.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QrRequest {

    private Long orderId;

    private String fanEmail;
}