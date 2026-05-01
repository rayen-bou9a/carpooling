package carpooling.example.carpooling.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import carpooling.example.carpooling.dto.NotificationDto;
import carpooling.example.carpooling.dto.TrajetDto;
import carpooling.example.carpooling.dto.UpdateTrajetDto;
import carpooling.example.carpooling.model.Chauffeur;
import carpooling.example.carpooling.model.Trajet;
import carpooling.example.carpooling.model.Vehicule;
import carpooling.example.carpooling.model.enums.StatutReservation;
import carpooling.example.carpooling.model.enums.StautTrajet;
import carpooling.example.carpooling.model.enums.TypeNotification;
import carpooling.example.carpooling.repository.ChauffeurRepository;
import carpooling.example.carpooling.repository.ReservationRepository;
import carpooling.example.carpooling.repository.TrajetRepository;
import carpooling.example.carpooling.repository.VehiculeRepository;

@Service
public class TrajetService {

    @Autowired
    TrajetRepository trajetRepository;

    @Autowired
    ChauffeurRepository chauffeurRepository;

    @Autowired
    VehiculeRepository vehiculeRepository;

    @Autowired
    ReservationRepository reservationRepository;

    @Autowired
    NotificationService notificationService;

    public void addTrajet(Long chauffeurId,Long vehiculeId,TrajetDto trajetDto){
        Trajet trajet = trajetDtoToTrajet(trajetDto);
        trajet.setStatutTrajet(StautTrajet.OUVERT);

        Chauffeur chauffeur = chauffeurRepository.findById(chauffeurId).orElse(null);
        Vehicule vehicule = vehiculeRepository.findById(vehiculeId).orElse(null);

        trajet.setChauffeur(chauffeur);
        trajet.setVehicule(vehicule);
        trajetRepository.save(trajet);
    }


    public void updateTrajet(Long trajetId,UpdateTrajetDto dto) {
        Trajet trajet = trajetRepository
            .findById(trajetId)
            .orElseThrow(() ->
                new RuntimeException(
                    "Trajet non trouvé"));

        if (trajet.getStatutTrajet() != StautTrajet.OUVERT) {
            throw new RuntimeException(
                "Impossible de modifier un trajet "
            + trajet.getStatutTrajet());
        }

        // Vérifie pas de réservations
        if (!trajet.getReservations().isEmpty()) {
            throw new RuntimeException(
                "Impossible de modifier un trajet "
            + "qui a des réservations !");
        }

        if (dto.getDateHeureDepart() != null)
            trajet.setDateHeureDepart(
                dto.getDateHeureDepart());

        if (Float.parseFloat(dto.getPrixPlace()) > 0)
            trajet.setPrixPlace(
                dto.getPrixPlace());
        
        if (dto.getCapaciteBagageTotal()!=null) {
            if (Float.parseFloat(dto.getCapaciteBagageTotal()) > 0)
            trajet.setCapaciteBagageTotal(
                dto.getCapaciteBagageTotal());

        }

        if (dto.getNbrePlacesTotal()!=null) {
            trajet.setNbrePlacesTotal(
                dto.getNbrePlacesTotal());
        }
        
        if (dto.getVehiculeId() != null) {
            Vehicule vehicule = vehiculeRepository
                .findById(dto.getVehiculeId())
                .orElseThrow(() ->
                    new RuntimeException(
                        "Vehicule non trouvé"));
            trajet.setVehicule(vehicule);
        }
        trajet.setPlaceArrierreDroit(dto.getPlaceArrierreDroit());
        trajet.setPlaceArrierreGauche(dto.getPlaceArrierreGauche());
        trajet.setPlaceAvantDroit(dto.getPlaceAvantDroit());
        trajet.setPlaceArrierreMilieu(dto.getPlaceArrierreMilieu());


        trajetRepository.save(trajet);
    }

    public void annulerTrajet(Long id){
        Trajet trajet = trajetRepository.findById(id).get();
        trajet.setStatutTrajet(StautTrajet.ANNULE);
        NotificationDto notificationDto=new NotificationDto();
        notificationDto.setTypeNotification(TypeNotification.ANNULATION_CHAUFFEUR);
        for(int i=0;i<trajet.getReservations().size();i++){
            notificationService.addNotification(trajet.getReservations().get(i).getPassager().getId(), notificationDto);
        }
        
        for(int i=0;i<trajet.getReservations().size();i++){
            trajet.getReservations().get(i).setStatutReservation(StatutReservation.ANNULE_PAR_CHAUFFEUR);
        }
        trajetRepository.save(trajet);
        
    }

    public TrajetDto getTrajet(Long id){
        return trajetToDto(trajetRepository.findById(id).get());
    }

    public List<TrajetDto> getAllTrajet(){
        List<TrajetDto> trajetsDto= new ArrayList<>();
        List<Trajet> trajets=trajetRepository.findAll();
        for(int i=0;i<trajets.size();i++){
            trajetsDto.add(trajetToDto(trajets.get(i)));
        }
        return trajetsDto;
    }

    public List<TrajetDto> getTrajetsByChauffeur(Long chauffeurId){
        List<TrajetDto> trajetsDto= new ArrayList<>();
        List<Trajet> trajets=trajetRepository.findAll();
        for(int i=0;i<trajets.size();i++){
            if(trajets.get(i).getChauffeur().getId().equals(chauffeurId))
                trajetsDto.add(trajetToDto(trajets.get(i)));
        }
        return trajetsDto;
    }

    public List<TrajetDto> rechercherTrajets(String villeDepart, String villeArrivee){
        List<TrajetDto> trajetsDto= new ArrayList<>();
        List<Trajet> trajets=trajetRepository.findAll();
        for(int i=0;i<trajets.size();i++){
            if(trajets.get(i).getVilleDepart().equals(villeDepart) && trajets.get(i).getVilleArrivee().equals(villeArrivee))
                trajetsDto.add(trajetToDto(trajets.get(i)));
        }
        return trajetsDto;
    }

    public List<TrajetDto> rechercherTrajetsParDate(String villeDepart, String villeArrivee, String date){
        try {
            // Parser la date d'entrée (accepte formats: yyyy-MM-dd, yyyy-MM-dd'T'HH:mm:ss, etc.)
            LocalDate dateRecherchee = parseDateFlexible(date);
            
            List<Trajet> trajets = trajetRepository.findAll();
            return trajets.stream()
                .filter(trajet -> trajet.getVilleDepart().equalsIgnoreCase(villeDepart) 
                    && trajet.getVilleArrivee().equalsIgnoreCase(villeArrivee)
                    && trajet.getDateHeureDepart().toLocalDate().equals(dateRecherchee))
                .map(this::trajetToDto)
                .collect(Collectors.toList());
        } catch (Exception e) {
            System.err.println("Erreur parsing date: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    // Méthode utilitaire pour parser flexiblement la date
    private LocalDate parseDateFlexible(String dateString) {
        String[] formats = {
            "yyyy-MM-dd",           // 2024-04-24
            "dd-MM-yyyy",           // 24-04-2024
            "dd/MM/yyyy",           // 24/04/2024
            "yyyy/MM/dd"            // 2024/04/24
        };
        
        for (String format : formats) {
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
                return LocalDate.parse(dateString, formatter);
            } catch (Exception e) {
                // Continuer avec le format suivant
            }
        }
        
        // Si aucun format simple ne fonctionne, essayer de parser un LocalDateTime
        try {
            LocalDateTime dateTime = LocalDateTime.parse(dateString);
            return dateTime.toLocalDate();
        } catch (Exception e) {
            throw new IllegalArgumentException("Format de date non reconnu: " + dateString);
        }
    }

    


    

    //functions//
    public Trajet trajetDtoToTrajet(TrajetDto trajetDto){
        Trajet trajet = new Trajet();
        trajet.setVilleDepart(trajetDto.getVilleDepart());
        trajet.setVilleArrivee(trajetDto.getVilleArrivee());
        trajet.setDateHeureDepart(trajetDto.getDateHeureDepart());
        trajet.setNbrePlacesTotal(trajetDto.getNbrePlacesTotal());
        trajet.setNbrePlacesDisponibles(trajetDto.getNbrePlacesDisponibles());
        trajet.setPrixPlace(trajetDto.getPrixPlace());
        trajet.setCapaciteBagagesDisponible(trajetDto.getCapaciteBagagesDisponible());
        trajet.setCapaciteBagageTotal(trajetDto.getCapaciteBagageTotal());
        trajet.setPlaceArrierreDroit(trajetDto.getPlaceArrierreDroit());
        trajet.setPlaceArrierreGauche(trajetDto.getPlaceArrierreGauche());
        trajet.setPlaceAvantDroit(trajetDto.getPlaceAvantDroit());
        trajet.setPlaceArrierreMilieu(trajetDto.getPlaceArrierreMilieu());
        return trajet;
    }

    public TrajetDto trajetToDto(Trajet trajet) {
        TrajetDto dto = new TrajetDto();
        dto.setVilleDepart(trajet.getVilleDepart());
        dto.setVilleArrivee(trajet.getVilleArrivee());
        dto.setDateHeureDepart(trajet.getDateHeureDepart());
        dto.setNbrePlacesTotal(trajet.getNbrePlacesTotal());
        dto.setNbrePlacesDisponibles(trajet.getNbrePlacesDisponibles());
        dto.setPrixPlace(trajet.getPrixPlace());
        dto.setCapaciteBagagesDisponible(trajet.getCapaciteBagagesDisponible());
        dto.setCapaciteBagageTotal(trajet.getCapaciteBagageTotal());
        dto.setChauffeurId(trajet.getChauffeur().getId());
        dto.setNomChauffeur(trajet.getChauffeur().getNom());
        dto.setNotemMoyenneChauffeur(trajet.getChauffeur().getNoteMoyenne());
        dto.setVehiculeId(trajet.getVehicule().getId());
        dto.setMarqueVehicule(trajet.getVehicule().getMarque());
        dto.setModeleVehicule(trajet.getVehicule().getModele());
        dto.setPlaceArrierreDroit(trajet.getPlaceArrierreDroit());
        dto.setPlaceArrierreGauche(trajet.getPlaceArrierreGauche());
        dto.setPlaceAvantDroit(trajet.getPlaceAvantDroit());
        dto.setPlaceArrierreMilieu(trajet.getPlaceArrierreMilieu());
        dto.setId(trajet.getId());
        dto.setStatutTrajet(trajet.getStatutTrajet());
        return dto;
    }
}
