package carpooling.example.carpooling.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import carpooling.example.carpooling.model.Evaluation;

@Repository
public interface EvaluationRepository extends JpaRepository<Evaluation,Long> {
    public List<Evaluation> findAllByChauffeurId(Long chauffeurId);
}
