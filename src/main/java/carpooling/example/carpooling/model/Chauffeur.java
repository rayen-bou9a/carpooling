package carpooling.example.carpooling.model;


import java.util.List;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

@Entity
@DiscriminatorValue("chauffeur")
public class Chauffeur extends User {
    String numeroPermis;
    Double noteMoyenne ;

    public Chauffeur(){
        noteMoyenne=0.0;
    }

    public String getNumeroPermis() {
        return this.numeroPermis;
    }

    public void setNumeroPermis(String numeroPermis) {
        this.numeroPermis = numeroPermis;
    }

    public Double getNoteMoyenne() {
        return this.noteMoyenne;
    }

    public void setNoteMoyenne(Double noteMoyenne) {
        this.noteMoyenne = noteMoyenne;
    }

    @OneToMany(mappedBy = "chauffeur")
    private List<Vehicule> vehicules;

    public List<Vehicule> getVehicules() {
        return this.vehicules;
    }

    public void setVehicules(List<Vehicule> vehicules) {
        this.vehicules = vehicules;
    }
    
    @OneToMany(mappedBy = "chauffeur")
    private List<Trajet> trajets;

    @OneToMany(mappedBy = "chauffeur")
    private List<Evaluation> evaluations;

}
