package carpooling.example.carpooling.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import carpooling.example.carpooling.dto.NotificationDto;
import carpooling.example.carpooling.dto.ReservationDto;
import carpooling.example.carpooling.dto.ReservationRegisterDto;
import carpooling.example.carpooling.model.Passager;
import carpooling.example.carpooling.model.Reservation;
import carpooling.example.carpooling.model.Trajet;
import carpooling.example.carpooling.model.enums.StatutReservation;
import carpooling.example.carpooling.model.enums.StautTrajet;
import carpooling.example.carpooling.model.enums.TypeNotification;
import carpooling.example.carpooling.repository.PassagerRepository;
import carpooling.example.carpooling.repository.ReservationRepository;
import carpooling.example.carpooling.repository.TrajetRepository;

@Service
public class ReservationService {

    @Autowired
    ReservationRepository reservationRepository;

    @Autowired
    PassagerRepository passagerRepository;

    @Autowired
    TrajetRepository trajetRepository;

    @Autowired
    NotificationService notificationService;

    public void addReservation(Long passgerId,Long trajetId,ReservationRegisterDto reservationRegisterDto){
        Passager passager = passagerRepository.findById(passgerId).get();
        Trajet trajet = trajetRepository.findById(trajetId).get();
        if (Integer.parseInt(trajet.getNbrePlacesDisponibles())>=Integer.parseInt(reservationRegisterDto.getNbrPlace())) {
            Reservation reservation=new Reservation();
            reservation.setNbrPlace(reservationRegisterDto.getNbrPlace());
            reservation.setPassager(passager);
            reservation.setTrajet(trajet);
            reservation.setStatutReservation(StatutReservation.ACTIVE);
            reservationRepository.save(reservation);
            trajet.setNbrePlacesDisponibles(String.valueOf(Integer.parseInt(trajet.getNbrePlacesDisponibles())-Integer.parseInt(reservationRegisterDto.getNbrPlace())));
            reservation.setPlaceAvantDroit(reservationRegisterDto.getPlaceAvantDroit());
            reservation.setPlaceArrierreGauche(reservationRegisterDto.getPlaceArrierreGauche());
            reservation.setPlaceArrierreMilieu(reservationRegisterDto.getPlaceArrierreMilieu());
            reservation.setPlaceArrierreDroit(reservationRegisterDto.getPlaceArrierreDroit());
            NotificationDto notificationDto=new NotificationDto();
            notificationDto.setTypeNotification(TypeNotification.RESERVATION_AJOUTER);
            notificationService.addNotification(trajet.getChauffeur().getId(),notificationDto);
            if(reservation.getPlaceAvantDroit()==true){
                trajet.setPlaceAvantDroit(true);
            }
            if (reservation.getPlaceArrierreDroit()==true) {
                trajet.setPlaceArrierreDroit(true);
            }
            if (reservation.getPlaceArrierreGauche()==true) {
                trajet.setPlaceArrierreGauche(true);
            }
            if (reservation.getPlaceArrierreMilieu()==true) {
                trajet.setPlaceArrierreMilieu(true);
            }
            if (Integer.parseInt(trajet.getNbrePlacesDisponibles()) == 0) {
                trajet.setStatutTrajet(StautTrajet.COMPLET);
                notificationDto.setTypeNotification(TypeNotification.TRAJET_COMPLET);
                notificationService.addNotification(trajet.getChauffeur().getId(),notificationDto);
            }

            trajetRepository.save(trajet);
        }

    }

    public void annulerReservation(Long reservationId){
        Reservation reservation=reservationRepository.findById(reservationId).get();
        Trajet trajet=reservation.getTrajet();
        NotificationDto notificationDto =new NotificationDto();
        notificationDto.setTypeNotification(TypeNotification.ANNULATION_PASSAGER);
        notificationService.addNotification(trajet.getChauffeur().getId(), notificationDto);
        reservation.setStatutReservation(StatutReservation.ANNULE);
        if (trajet.getNbrePlacesDisponibles().equals("0")) {
            trajet.setStatutTrajet(StautTrajet.OUVERT);
        }
        trajet.setNbrePlacesDisponibles(String.valueOf(
            Integer.parseInt(trajet.getNbrePlacesDisponibles())+
            Integer.parseInt(reservation.getNbrPlace())));
        
        trajetRepository.save(trajet);
        reservationRepository.save(reservation);

    }

    public ReservationDto getReservation(Long id){
        Reservation reservation=reservationRepository.findById(id).get();
        return reservationToDto(reservation);
    }

    public List<ReservationDto> getAllReservations(Long passagerId){
        List<Reservation> reservations=reservationRepository.findByPassagerId(passagerId);
        List<ReservationDto> reservationDtos=new ArrayList<>();
        for(int i=0;i<reservations.size();i++){
            reservationDtos.add(reservationToDto(reservations.get(i)));
        }
        return reservationDtos;
    }
    //function//
    public ReservationDto reservationToDto(Reservation reservation){
        ReservationDto reservationDto=new ReservationDto();
        reservationDto.setDateReservation(reservation.getDateReservation());
        reservationDto.setNbrPlace(reservation.getNbrPlace());
        reservationDto.setStatutReservation(reservation.getStatutReservation());
        reservationDto.setPlaceAvantDroit(reservation.getPlaceAvantDroit());
        reservationDto.setPlaceArrierreGauche(reservation.getPlaceArrierreGauche());
        reservationDto.setPlaceArrierreMilieu(reservation.getPlaceArrierreMilieu());
        reservationDto.setPlaceArrierreDroit(reservation.getPlaceArrierreDroit());
        reservationDto.setId(reservation.getId());

        reservationDto.setTrajet_id(reservation.getTrajet().getId());
        reservationDto.setDateHeureDepart(reservation.getTrajet().getDateHeureDepart());
        reservationDto.setVilleDepart(reservation.getTrajet().getVilleDepart());
        reservationDto.setVilleArrivee(reservation.getTrajet().getVilleArrivee());
        reservationDto.setPrixPlace(reservation.getTrajet().getPrixPlace());
        reservationDto.setStatutTrajet(reservation.getTrajet().getStatutTrajet());

        reservationDto.setNomChauffeur(reservation.getTrajet().getChauffeur().getNom());
        reservationDto.setNoteMoyenne(reservation.getTrajet().getChauffeur().getNoteMoyenne());

        return reservationDto;
    }

}
