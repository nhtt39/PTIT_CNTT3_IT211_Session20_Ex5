package btvn.it211_ss20_ex5.repository;

import btvn.it211_ss20_ex5.entity.BookingOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingOrderRepository extends JpaRepository<BookingOrder, Long> {
}