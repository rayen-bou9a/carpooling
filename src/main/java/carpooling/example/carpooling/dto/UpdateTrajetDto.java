package carpooling.example.carpooling.dto;

import java.time.LocalDateTime;

public class UpdateTrajetDto {
    private LocalDateTime dateHeureDepart;
    private String nbrePlacesTotal;
    private String prixPlace;
    private String capaciteBagageTotal;
    private Long vehiculeId;

    private boolean placeAvantDroit = false;
    private boolean placeArrierreGauche = false;
    private boolean placeArrierreMilieu = false;
    private boolean placeArrierreDroit = false;
    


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

    public String getPrixPlace() {
        return this.prixPlace;
    }

    public void setPrixPlace(String prixPlace) {
        this.prixPlace = prixPlace;
    }

    public String getCapaciteBagageTotal() {
        return this.capaciteBagageTotal;
    }

    public void setCapaciteBagageTotal(String capaciteBagageTotal) {
        this.capaciteBagageTotal = capaciteBagageTotal;
    }

    public Long getVehiculeId() {
        return this.vehiculeId;
    }

    public void setVehiculeId(Long vehiculeId) {
        this.vehiculeId = vehiculeId;
    }


}
