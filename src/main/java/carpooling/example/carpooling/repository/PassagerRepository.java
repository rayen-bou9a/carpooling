package carpooling.example.carpooling.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import carpooling.example.carpooling.model.Passager;

@Repository
public interface PassagerRepository extends JpaRepository<Passager,Long>{

}
