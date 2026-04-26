package carpooling.example.carpooling.dto;

public class VehiculeAddDto {
    String marque;
    String modele;
    String couleur;
    String matricule;
    String nombrePlaces;
    String capaciteBagages;
    Long id;


    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }



    public String getMarque() {
        return this.marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModele() {
        return this.modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public String getCouleur() {
        return this.couleur;
    }

    public void setCouleur(String couleur) {
        this.couleur = couleur;
    }

    public String getMatricule() {
        return this.matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public String getNombrePlaces() {
        return this.nombrePlaces;
    }

    public void setNombrePlaces(String nombrePlaces) {
        this.nombrePlaces = nombrePlaces;
    }

    public String getCapaciteBagages() {
        return this.capaciteBagages;
    }

    public void setCapaciteBagages(String capaciteBagages) {
        this.capaciteBagages = capaciteBagages;
    }

}
