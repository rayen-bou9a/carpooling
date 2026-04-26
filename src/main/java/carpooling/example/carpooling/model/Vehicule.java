package carpooling.example.carpooling.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehiculs")
public class Vehicule {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        String marque;
        String modele;
        String couleur;
        String matricule;
        String nombrePlaces;
        String capaciteBagages;

    
        public Vehicule() {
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

        @ManyToOne
        @JoinColumn(name="chauffeur_id")
        private Chauffeur chauffeur;
        

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Chauffeur getChauffeur() {
        return this.chauffeur;
    }

    public void setChauffeur(Chauffeur chauffeur) {
        this.chauffeur = chauffeur;
    }

    @OneToMany(mappedBy = "vehicule")
    private List<Trajet> trajets;
    

    public List<Trajet> getTrajets() {
        return this.trajets;
    }

    public void setTrajets(List<Trajet> trajets) {
        this.trajets = trajets;
    }
    
}
