package carpooling.example.carpooling.model;



import java.time.LocalDateTime;
import java.util.List;

import carpooling.example.carpooling.model.enums.StautTrajet;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "trajets")
public class Trajet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String villeDepart;
    private String villeArrivee;
    private LocalDateTime dateHeureDepart;
    private String nbrePlacesTotal;
    private String nbrePlacesDisponibles;
    private String prixPlace;
    private String capaciteBagagesDisponible;
    private String capaciteBagageTotal;
    private boolean placeAvantDroit = false;
    private boolean placeArrierreGauche = false;
    private boolean placeArrierreMilieu = false;
    private boolean placeArrierreDroit = false;
    @Enumerated(EnumType.STRING)
    private StautTrajet statutTrajet;



    public boolean isPlaceAvantDroit() {
        return this.placeAvantDroit;
    }

    public boolean getPlaceAvantDroit() {
        return this.placeAvantDroit;
    }

    public void setPlaceAvantDroit(boolean placeAvantDroit) {
        this.placeAvantDroit = placeAvantDroit;
    }

    public boolean isPlaceArrierreGauche() {
        return this.placeArrierreGauche;
    }

    public boolean getPlaceArrierreGauche() {
        return this.placeArrierreGauche;
    }

    public void setPlaceArrierreGauche(boolean placeArrierreGauche) {
        this.placeArrierreGauche = placeArrierreGauche;
    }

    public boolean isPlaceArrierreMilieu() {
        return this.placeArrierreMilieu;
    }

    public boolean getPlaceArrierreMilieu() {
        return this.placeArrierreMilieu;
    }

    public void setPlaceArrierreMilieu(boolean placeArrierreMilieu) {
        this.placeArrierreMilieu = placeArrierreMilieu;
    }

    public boolean isPlaceArrierreDroit() {
        return this.placeArrierreDroit;
    }

    public boolean getPlaceArrierreDroit() {
        return this.placeArrierreDroit;
    }

    public void setPlaceArrierreDroit(boolean placeArrierreDroit) {
        this.placeArrierreDroit = placeArrierreDroit;
    }


    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getVilleDepart() {
        return this.villeDepart;
    }

    public void setVilleDepart(String villeDepart) {
        this.villeDepart = villeDepart;
    }

    public String getVilleArrivee() {
        return this.villeArrivee;
    }

    public void setVilleArrivee(String villeArrivee) {
        this.villeArrivee = villeArrivee;
    }


    public LocalDateTime getDateHeureDepart() {
        return this.dateHeureDepart;
    }

    public void setDateHeureDepart(LocalDateTime dateHeureDepart) {
        this.dateHeureDepart = dateHeureDepart;
    }

    public StautTrajet getStatutTrajet() {
        return this.statutTrajet;
    }

    public void setStatutTrajet(StautTrajet statutTrajet) {
        this.statutTrajet = statutTrajet;
    }
    

    public String getNbrePlacesTotal() {
        return this.nbrePlacesTotal;
    }

    public void setNbrePlacesTotal(String nbrePlacesTotal) {
        this.nbrePlacesTotal = nbrePlacesTotal;
    }

    public String getNbrePlacesDisponibles() {
        return this.nbrePlacesDisponibles;
    }

    public void setNbrePlacesDisponibles(String nbrePlacesDisponibles) {
        this.nbrePlacesDisponibles = nbrePlacesDisponibles;
    }

    public String getPrixPlace() {
        return this.prixPlace;
    }

    public void setPrixPlace(String prixPlace) {
        this.prixPlace = prixPlace;
    }

    public String getCapaciteBagagesDisponible() {
        return this.capaciteBagagesDisponible;
    }

    public void setCapaciteBagagesDisponible(String capaciteBagagesDisponible) {
        this.capaciteBagagesDisponible = capaciteBagagesDisponible;
    }

    public String getCapaciteBagageTotal() {
        return this.capaciteBagageTotal;
    }

    public void setCapaciteBagageTotal(String capaciteBagageTotal) {
        this.capaciteBagageTotal = capaciteBagageTotal;
    }

    @ManyToOne
    @JoinColumn(name = "vehicule_id")
    Vehicule vehicule;


    public Vehicule getVehicule() {
        return this.vehicule;
    }

    public void setVehicule(Vehicule vehicule) {
        this.vehicule = vehicule;
    }

    @ManyToOne
    @JoinColumn(name = "chauffeur_id")
    Chauffeur chauffeur;


    public Chauffeur getChauffeur() {
        return this.chauffeur;
    }

    public void setChauffeur(Chauffeur chauffeur) {
        this.chauffeur = chauffeur;
    }
    
    @OneToMany(mappedBy = "trajet")
    private List<Reservation> reservations;


    public List<Reservation> getReservations() {
        return this.reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }


}
