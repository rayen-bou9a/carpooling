package carpooling.example.carpooling.controler;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RestController;

import carpooling.example.carpooling.dto.NotificationDto;
import carpooling.example.carpooling.service.NotificationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;




@Controller
@RestController
public class NotificationController {

    @Autowired
    NotificationService notificationService;

    @GetMapping("/user/{userId}/notification")
    public List<NotificationDto> getNotificationsByUserId(@PathVariable Long userId) {
        return notificationService.getAllNotificationByUserId(userId);
    }

    @GetMapping("/notification/{notifId}")
    public NotificationDto getNotificationById(@PathVariable Long notifId) {
        return notificationService.getNotificationById(notifId);
    }

    @PatchMapping("/notification/{notifId}")
    public void updateNotification(@PathVariable Long notifId) {
        notificationService.updateNotification(notifId);
    }
    
    

}
