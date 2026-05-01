package carpooling.example.carpooling.model;

import java.time.LocalDateTime;

import carpooling.example.carpooling.model.enums.TypeNotification;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.GenerationType;

@Entity
@Table(name = "notification")
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String message;
    private boolean isLue=false;
    private LocalDateTime date;
    @Enumerated(EnumType.STRING)
    private TypeNotification typeNotification;

    @PrePersist
    protected void onCreate() {
        this.date = LocalDateTime.now();
    }


    public TypeNotification getTypeNotification() {
        return this.typeNotification;
    }

    public void setTypeNotification(TypeNotification typeNotification) {
        this.typeNotification = typeNotification;
    }


    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isIsLue() {
        return this.isLue;
    }

    public boolean getIsLue() {
        return this.isLue;
    }

    public void setIsLue(boolean isLue) {
        this.isLue = isLue;
    }

    public LocalDateTime getDate() {
        return this.date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    @ManyToOne
    @JoinColumn(name = "user_id")
    User user;


    public User getUser() {
        return this.user;
    }

    public void setUser(User user) {
        this.user = user;
    }


    

}
