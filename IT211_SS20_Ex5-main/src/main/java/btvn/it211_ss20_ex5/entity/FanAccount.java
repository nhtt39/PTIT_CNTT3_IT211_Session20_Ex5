package btvn.it211_ss20_ex5.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "fan_accounts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FanAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;

    private String password;

    private String fullName;

    private String role;
}