package btvn.it211_ss20_ex5.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "auth_sessions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String refreshTokenValue;

    @Column(columnDefinition = "TEXT")
    private String accessTokenValue;

    private Boolean isRevoked;

    private Boolean isExpired;

    @ManyToOne
    @JoinColumn(name = "fan_id")
    private FanAccount fan;
}