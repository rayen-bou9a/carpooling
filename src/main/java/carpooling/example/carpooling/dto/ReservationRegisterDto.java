package carpooling.example.carpooling.dto;

public class ReservationRegisterDto {
    private String nbrPlace;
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



    public String getNbrPlace() {
        return this.nbrPlace;
    }

    public void setNbrPlace(String nbrPlace) {
        this.nbrPlace = nbrPlace;
    }

}
