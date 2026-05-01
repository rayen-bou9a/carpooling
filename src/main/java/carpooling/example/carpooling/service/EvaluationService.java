package carpooling.example.carpooling.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import carpooling.example.carpooling.dto.EvaluationDto;
import carpooling.example.carpooling.model.Chauffeur;
import carpooling.example.carpooling.model.Evaluation;
import carpooling.example.carpooling.model.Reservation;
import carpooling.example.carpooling.repository.ChauffeurRepository;
import carpooling.example.carpooling.repository.EvaluationRepository;
import carpooling.example.carpooling.repository.ReservationRepository;

@Service
public class EvaluationService {
    
    @Autowired
    EvaluationRepository evaluationRepository;

    @Autowired
    ChauffeurRepository chauffeurRepository;

    @Autowired
    ReservationRepository reservationRepository;

    public void addEvaluation(EvaluationDto evaluationDto,Long reservationId){
        Evaluation evaluation=dtoToEvaluation(evaluationDto);
        Reservation reservation=reservationRepository.findById(reservationId).get();
        evaluation.setReservation(reservation);
        Long chauffeurId= reservation.getTrajet().getChauffeur().getId();
        Chauffeur chauffeur=chauffeurRepository.findById(chauffeurId).get();
        evaluation.setChauffeur(chauffeur);
        if (chauffeur.getNoteMoyenne()==0){
            chauffeur.setNoteMoyenne(Double.parseDouble(evaluation.getNote()));
        }else{
            chauffeur.setNoteMoyenne((chauffeur.getNoteMoyenne()+Float.parseFloat(evaluation.getNote()))/2);
        }
        
        evaluationRepository.save(evaluation);

    }

    public List<EvaluationDto> getAlleEvaluation(Long chauffeurId){
        List<EvaluationDto> evaluationDtos =evaluationListToDtoList(evaluationRepository.findAllByChauffeurId(chauffeurId));
        return evaluationDtos;
    }
    



    //functions//
    public Evaluation dtoToEvaluation(EvaluationDto dto){
        Evaluation evaluation =new Evaluation();
        evaluation.setCommentaire(dto.getCommentaire());
        evaluation.setNote(dto.getNote());

        return evaluation;
    }

    public EvaluationDto evaluationToDto(Evaluation evaluation){
        EvaluationDto dto = new EvaluationDto();
        dto.setCommentaire(evaluation.getCommentaire());
        dto.setNote(evaluation.getNote());
        dto.setChauffeurId(evaluation.getChauffeur().getId());
        dto.setPassagerId(evaluation.getReservation().getPassager().getId());
        dto.setNomPassager(evaluation.getReservation().getPassager().getNom());
        return dto;
    }

    public List<EvaluationDto> evaluationListToDtoList(List<Evaluation> evaluations){
        List<EvaluationDto> evaluationDtos = new ArrayList<>();
        for (Evaluation evaluation : evaluations) {
            evaluationDtos.add(evaluationToDto(evaluation));
        }
        return evaluationDtos;
    }

}
