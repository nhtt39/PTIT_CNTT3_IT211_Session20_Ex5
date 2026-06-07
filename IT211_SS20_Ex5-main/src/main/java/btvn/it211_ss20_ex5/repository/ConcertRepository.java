package btvn.it211_ss20_ex5.repository;

import btvn.it211_ss20_ex5.entity.Concert;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConcertRepository extends JpaRepository<Concert, Long> {
}