package com.juniperhouse;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface BookingRepository extends JpaRepository<Booking,Long> {
 List<Booking> findByEmailIgnoreCaseOrderByIdDesc(String email);
 List<Booking> findByStatusAndCheckinLessThanAndCheckoutGreaterThan(String status,String checkout,String checkin);
 Booking findByReference(String reference);
}