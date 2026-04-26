package carpooling.example.carpooling.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import carpooling.example.carpooling.model.Trajet;

@Repository
public interface TrajetRepository extends JpaRepository<Trajet,Long> {

}
