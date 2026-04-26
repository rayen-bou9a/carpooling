package carpooling.example.carpooling.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import carpooling.example.carpooling.model.Chauffeur;

@Repository
public interface ChauffeurRepository extends JpaRepository<Chauffeur,Long>{

}
