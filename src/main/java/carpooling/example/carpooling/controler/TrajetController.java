package carpooling.example.carpooling.controler;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import carpooling.example.carpooling.dto.TrajetDto;
import carpooling.example.carpooling.dto.UpdateTrajetDto;
import carpooling.example.carpooling.service.TrajetService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;





@RestController
public class TrajetController {
    @Autowired
    private TrajetService trajetService;

    @PostMapping("/chauffeur/{chauffeurId}/vehicule/{vehiculeId}/trajet")
    public void posttrajet(@PathVariable Long chauffeurId ,@PathVariable Long vehiculeId,@RequestBody TrajetDto trajetDto) {
        trajetService.addTrajet(chauffeurId, vehiculeId, trajetDto);
    }

    @GetMapping("/trajet")
    public List<TrajetDto> getAllTrajet() {
        return trajetService.getAllTrajet();
    }

    @GetMapping("/trajet/{id}")
    public TrajetDto getTrajetById(@PathVariable Long id) {
        return trajetService.getTrajet(id);
    }

    @GetMapping("/chauffeur/{chauffeurId}/trajet")
    public List<TrajetDto> getTrajetByChauffeur(@PathVariable Long chauffeurId) {
        return trajetService.getTrajetsByChauffeur(chauffeurId);
    }

    @GetMapping("/trajet/recherche")
    public List<TrajetDto> rechercherTrajet(@RequestParam String villeDepart,
        @RequestParam String villeArrivee,
        @RequestParam(required = false) String date) {

           if (date!=null) {
                return trajetService.rechercherTrajetsParDate(villeDepart, villeArrivee, date);
           }
           return trajetService.rechercherTrajets(villeDepart, villeArrivee);
    }

    @PatchMapping("/trajet/{id}")
    public void updateTrajet(@PathVariable Long id, @RequestBody UpdateTrajetDto updateTrajetDto) {
        trajetService.updateTrajet(id, updateTrajetDto);
    }

    @PatchMapping("/trajet/{id}/annuler")
    public void annulerTrajet(@PathVariable Long id) {
        trajetService.annulerTrajet(id);
    }
    



}
