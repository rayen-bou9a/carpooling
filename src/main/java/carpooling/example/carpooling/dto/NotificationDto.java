package carpooling.example.carpooling.dto;

import java.time.LocalDateTime;

import carpooling.example.carpooling.model.enums.TypeNotification;

public class NotificationDto {

    private String message;
    private boolean isLue;
    private LocalDateTime date;
    private TypeNotification typeNotification;
    private Long id;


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

    public TypeNotification getTypeNotification() {
        return this.typeNotification;
    }

    public void setTypeNotification(TypeNotification typeNotification) {
        this.typeNotification = typeNotification;
    }



}
