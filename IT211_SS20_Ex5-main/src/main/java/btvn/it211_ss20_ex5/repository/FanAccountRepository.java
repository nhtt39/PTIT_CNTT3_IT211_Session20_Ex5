package btvn.it211_ss20_ex5.repository;

import btvn.it211_ss20_ex5.entity.FanAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FanAccountRepository extends JpaRepository<FanAccount, Long> {

    Optional<FanAccount> findByEmail(String email);
}