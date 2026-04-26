package carpooling.example.carpooling.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import carpooling.example.carpooling.model.Vehicule;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule,Long> {

}
