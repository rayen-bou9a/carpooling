package carpooling.example.carpooling.model;


import java.util.List;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

@Entity
@DiscriminatorValue("passager")
public class Passager extends User {
    
    @OneToMany(mappedBy = "passager")
    private List<Reservation> reservations;


    public List<Reservation> getReservations() {
        return this.reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

}
