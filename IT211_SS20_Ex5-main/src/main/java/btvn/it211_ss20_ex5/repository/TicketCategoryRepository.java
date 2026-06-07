package btvn.it211_ss20_ex5.repository;

import btvn.it211_ss20_ex5.entity.TicketCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketCategoryRepository extends JpaRepository<TicketCategory, Long> {
}