package carpooling.example.carpooling.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import carpooling.example.carpooling.model.Reservation;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation,Long>{
    List<Reservation> findByPassagerId(Long passagerId);
    
}
