package carpooling.example.carpooling.model;


import java.time.LocalDateTime;
import java.util.List;

import carpooling.example.carpooling.model.enums.StatutUser;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;


@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "role")
@Table(name = "users")
public abstract class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    private String nom;
    private String email;
    private String password;
    private String telephone;
    @Enumerated(EnumType.STRING)
    private StatutUser statut;
    private LocalDateTime dateCreation;


    @PrePersist
    protected void onCreate() {
        this.dateCreation = LocalDateTime.now();
    }

    public LocalDateTime getDateCreation() {
        return this.dateCreation;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public StatutUser getStatut() {
        return this.statut;
    }

    public void setStatut(StatutUser statut) {
        this.statut = statut;
    }

    public User(){

    }

    public User(String nom, String email, String password, String telephone) {
        this.nom = nom;
        this.email = email;
        this.password = password;
        this.telephone = telephone;
    }

    public Long getId(){
        return this.id;
    }

    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getTelephone() {
        return this.telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    @OneToMany(mappedBy = "user")
    List<Notification> notifications;
    
    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public List<Notification> getNotifications() {
        return this.notifications;
    }

    public void setNotifications(List<Notification> notifications) {
        this.notifications = notifications;
    }


   

}
