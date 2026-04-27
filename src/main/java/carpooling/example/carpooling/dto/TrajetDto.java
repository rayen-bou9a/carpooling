package carpooling.example.carpooling.dto;

import java.time.LocalDateTime;

import carpooling.example.carpooling.model.enums.StautTrajet;

public class TrajetDto {
    private Long id;
    private String villeDepart;
    private String villeArrivee;
    private LocalDateTime dateHeureDepart;
    private String nbrePlacesTotal;
    private String nbrePlacesDisponibles;
    private String prixPlace;
    private String capaciteBagagesDisponible;
    private String capaciteBagageTotal;
    private StautTrajet statutTrajet;

    private boolean placeAvantDroit = false;
    private boolean placeArrierreGauche = false;
    private boolean placeArrierreMilieu = false;
    private boolean placeArrierreDroit = false;
    

    private Long chauffeurId;
    private String nomChauffeur;
    private Double notemMoyenneChauffeur;


    private Long vehiculeId;
    private String marqueVehicule;
    private String modeleVehicule;


    public StautTrajet getStatutTrajet() {
        return this.statutTrajet;
    }

    public void setStatutTrajet(StautTrajet statutTrajet) {
        this.statutTrajet = statutTrajet;
    }


    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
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


    public Long getChauffeurId() {
        return this.chauffeurId;
    }

    public void setChauffeurId(Long chauffeurId) {
        this.chauffeurId = chauffeurId;
    }

    public String getNomChauffeur() {
        return this.nomChauffeur;
    }

    public void setNomChauffeur(String nomChauffeur) {
        this.nomChauffeur = nomChauffeur;
    }

    public Double getNotemMoyenneChauffeur() {
        return this.notemMoyenneChauffeur;
    }

    public void setNotemMoyenneChauffeur(Double notemMoyenneChauffeur) {
        this.notemMoyenneChauffeur = notemMoyenneChauffeur;
    }

    public Long getVehiculeId() {
        return this.vehiculeId;
    }

    public void setVehiculeId(Long vehiculeId) {
        this.vehiculeId = vehiculeId;
    }

    public String getMarqueVehicule() {
        return this.marqueVehicule;
    }

    public void setMarqueVehicule(String marqueVehicule) {
        this.marqueVehicule = marqueVehicule;
    }

    public String getModeleVehicule() {
        return this.modeleVehicule;
    }

    public void setModeleVehicule(String modeleVehicule) {
        this.modeleVehicule = modeleVehicule;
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

}
