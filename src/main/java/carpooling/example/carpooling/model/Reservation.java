package carpooling.example.carpooling.model;

import java.time.LocalDateTime;

import carpooling.example.carpooling.model.enums.StatutReservation;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;

@Entity
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime dateReservation;
    private String nbrPlace;
    @Enumerated(EnumType.STRING)
    private StatutReservation StatutReservation;
    private boolean placeAvantDroit;
    private boolean placeArrierreGauche;
    private boolean placeArrierreMilieu;
    private boolean placeArrierreDroit;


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



    @PrePersist
    protected void onCreate() {
        this.dateReservation = LocalDateTime.now();
    }


    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getDateReservation() {
        return this.dateReservation;
    }

    public void setDateReservation(LocalDateTime dateReservation) {
        this.dateReservation = dateReservation;
    }

    public String getNbrPlace() {
        return this.nbrPlace;
    }

    public void setNbrPlace(String nbrPlace) {
        this.nbrPlace = nbrPlace;
    }

    public StatutReservation getStatutReservation() {
        return this.StatutReservation;
    }

    public void setStatutReservation(StatutReservation StatutReservation) {
        this.StatutReservation = StatutReservation;
    }

    @ManyToOne
    @JoinColumn(name = "passager_id")
    private Passager passager;


    public Passager getPassager() {
        return this.passager;
    }

    public void setPassager(Passager passager) {
        this.passager = passager;
    }

    @ManyToOne
    @JoinColumn(name = "trajet_id")
    private Trajet trajet;


    public Trajet getTrajet() {
        return this.trajet;
    }

    public void setTrajet(Trajet trajet) {
        this.trajet = trajet;
    }


    @OneToOne(mappedBy = "reservation")
    private Evaluation evaluation;


    public Evaluation getEvaluation() {
        return this.evaluation;
    }

    public void setEvaluation(Evaluation evaluation) {
        this.evaluation = evaluation;
    }


}
