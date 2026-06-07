package btvn.it211_ss20_ex5.repository;

import btvn.it211_ss20_ex5.entity.BookingItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingItemRepository extends JpaRepository<BookingItem, Long> {
}