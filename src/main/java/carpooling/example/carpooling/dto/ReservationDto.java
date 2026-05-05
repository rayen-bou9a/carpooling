package carpooling.example.carpooling.dto;

import java.time.LocalDateTime;

import carpooling.example.carpooling.model.enums.StatutReservation;
import carpooling.example.carpooling.model.enums.StautTrajet;

public class ReservationDto {
    private LocalDateTime dateReservation;
    private String nbrPlace;
    private StatutReservation statutReservation;
    private boolean placeAvantDroit;
    private boolean placeArrierreGauche;
    private boolean placeArrierreMilieu;
    private boolean placeArrierreDroit;
    private Long id;

    private Long trajet_id;
    private String villeDepart;
    private String villeArrivee;
    private LocalDateTime dateHeureDepart;
    private String prixPlace;
    private StautTrajet statutTrajet;

    private String nomChauffeur;
    private Double noteMoyenne;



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

    public String getPrixPlace() {
        return this.prixPlace;
    }

    public void setPrixPlace(String prixPlace) {
        this.prixPlace = prixPlace;
    }

    public StautTrajet getStatutTrajet() {
        return this.statutTrajet;
    }

    public void setStatutTrajet(StautTrajet statutTrajet) {
        this.statutTrajet = statutTrajet;
    }

    public String getNomChauffeur() {
        return this.nomChauffeur;
    }

    public void setNomChauffeur(String nomChauffeur) {
        this.nomChauffeur = nomChauffeur;
    }

    public Double getNoteMoyenne() {
        return this.noteMoyenne;
    }

    public void setNoteMoyenne(Double noteMoyenne) {
        this.noteMoyenne = noteMoyenne;
    }



    public Long getTrajet_id() {
        return this.trajet_id;
    }

    public void setTrajet_id(Long trajet_id) {
        this.trajet_id = trajet_id;
    }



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
        return this.statutReservation;
    }

    public void setStatutReservation(StatutReservation statutReservation) {
        this.statutReservation = statutReservation;
    }


}

