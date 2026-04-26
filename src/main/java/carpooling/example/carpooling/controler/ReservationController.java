package carpooling.example.carpooling.controler;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import carpooling.example.carpooling.dto.ReservationDto;
import carpooling.example.carpooling.dto.ReservationRegisterDto;
import carpooling.example.carpooling.service.ReservationService;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;



@RestController
public class ReservationController {

    @Autowired
    ReservationService reservationService;

    @PostMapping("passagers/{passagerId}/trajets/{trajetId}/reservation")
    public void postReservation(@PathVariable Long passagerId,@PathVariable Long trajetId,@RequestBody ReservationRegisterDto reservationRegisterDto) {
        reservationService.addReservation(passagerId, trajetId, reservationRegisterDto);
        
    }

    @GetMapping("/reservation/{id}")
    public ReservationDto getReservation(@PathVariable Long id) {
        return reservationService.getReservation(id);
    }
    
    @GetMapping("/passagers/{passagerId}/reservations")
    public List<ReservationDto> getAllPassagerReservation(@PathVariable Long passagerId) {
        return reservationService.getAllReservations(passagerId);
    }
    
    @PatchMapping("/reservation/{id}")
    public void annulerReservation(@PathVariable Long id){
        reservationService.annulerReservation(id);
    }
    

}
