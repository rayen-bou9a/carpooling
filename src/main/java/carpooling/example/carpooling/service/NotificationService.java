package carpooling.example.carpooling.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import carpooling.example.carpooling.dto.NotificationDto;
import carpooling.example.carpooling.model.Notification;
import carpooling.example.carpooling.model.User;
import carpooling.example.carpooling.model.enums.TypeNotification;
import carpooling.example.carpooling.repository.NotificationRepository;
import carpooling.example.carpooling.repository.UserRepository;

@Service
public class NotificationService {
    @Autowired 
    NotificationRepository notificationRepository;

    @Autowired
    UserRepository userRepository;

    public void addNotification(Long idUser,NotificationDto notificationDto){
        Notification notification=new Notification();
        User user=userRepository.findById(idUser).get();
        notification.setUser(user);
        if(notificationDto.getTypeNotification()==TypeNotification.ANNULATION_PASSAGER){
            notification.setMessage("Le passager "+user.getNom()+" a annuler le trajet");
            notification.setTypeNotification(TypeNotification.ANNULATION_PASSAGER);
        }else if(notificationDto.getTypeNotification()==TypeNotification.ANNULATION_CHAUFFEUR){
            notification.setMessage("Le chauffeur "+user.getNom()+" a annuler le trajet fait voir des trajets similaires");
            notification.setTypeNotification(TypeNotification.ANNULATION_CHAUFFEUR);
        }else if(notificationDto.getTypeNotification()==TypeNotification.RESERVATION_AJOUTER){
            notification.setMessage("Le passager "+user.getNom()+" a ajouté une réservation");
            notification.setTypeNotification(TypeNotification.RESERVATION_AJOUTER);
        }else if(notificationDto.getTypeNotification()==TypeNotification.TRAJET_COMPLET){
            notification.setMessage("Le trajet est complet");
            notification.setTypeNotification(TypeNotification.TRAJET_COMPLET);
        }else if(notificationDto.getTypeNotification()==TypeNotification.RAPPEL_TRAJET){
            notification.setMessage("Rappel: votre trajet est prévu pour demain");
            notification.setTypeNotification(TypeNotification.RAPPEL_TRAJET);
        }

        notificationRepository.save(notification);
    }

    public void updateNotification(Long idNotif){
        Notification notification=notificationRepository.findById(idNotif).get();
        notification.setIsLue(true);
        notificationRepository.save(notification);
    }

    public NotificationDto getNotificationById(Long idNotif){
        Notification notification=notificationRepository.findById(idNotif).get();
        return notificationToNotificationDto(notification);
    }

    public List<NotificationDto> getAllNotificationByUserId(Long idUser){
        List<Notification> notifications=notificationRepository.findAllByUserId(idUser);
        List<NotificationDto> notificationDtos=new ArrayList<>();
        for (Notification notification : notifications) {
            notificationDtos.add(notificationToNotificationDto(notification));
        }
        return notificationDtos;
    }


    //functions
    public NotificationDto notificationToNotificationDto(Notification notification){
        NotificationDto notificationDto=new NotificationDto();
        notificationDto.setMessage(notification.getMessage());
        notificationDto.setIsLue(notification.isIsLue());
        notificationDto.setDate(notification.getDate());
        notificationDto.setTypeNotification(notification.getTypeNotification());
        notificationDto.setId(notification.getId());
        return notificationDto;
    }


}
