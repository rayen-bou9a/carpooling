package carpooling.example.carpooling.controler;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import carpooling.example.carpooling.dto.EvaluationDto;
import carpooling.example.carpooling.service.EvaluationService;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;




@RestController
public class EvaluationController {

    @Autowired
    EvaluationService evaluationService;

    @PostMapping("/reservation/{reservationId}/evaluation")
    public void postMethodName(@RequestBody EvaluationDto evaluationDto,@PathVariable Long reservationId) {
        evaluationService.addEvaluation(evaluationDto, reservationId);
        
    }

    @GetMapping("/chauffeur/{chauffeurId}/evaluation")
    public List<EvaluationDto> getMethodName(@PathVariable Long chauffeurId) {
        return evaluationService.getAlleEvaluation(chauffeurId);
    }
    
    


}
