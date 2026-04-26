package carpooling.example.carpooling.controler;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import carpooling.example.carpooling.dto.UserDto;
import carpooling.example.carpooling.service.AdminService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;







@RestController
public class AdminControleur {
    @Autowired
    AdminService adminService;
    @GetMapping("/admin/users")
    public List<UserDto> getAllUsers(){
        return adminService.getAllUsers();

    }

    @DeleteMapping("/admin/users/{id}")
    public void deleteUser(@PathVariable Long id){
        adminService.deleteUser(id);
    }

    @PatchMapping("admin/users/{id}/block")
    public void blockUser(@PathVariable Long id) {
        adminService.blockUser(id);
        
    }

    @PatchMapping("admin/users/{id}/suspend")
    public void suspendUser(@PathVariable Long id) {
        adminService.suspendUser(id);
    }

    @PatchMapping("admin/users/{id}/reactivate")
    public void postReactivateUser(@PathVariable Long id) {
        adminService.reactivateUser(id);
    }

}
