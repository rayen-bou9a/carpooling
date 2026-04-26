package carpooling.example.carpooling.dto;

import java.time.LocalDateTime;

public class UpdateTrajetDto {
    private LocalDateTime dateHeureDepart;
    private String nbrePlacesTotal;
    private String prixPlace;
    private String capaciteBagageTotal;
    private Long vehiculeId;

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
