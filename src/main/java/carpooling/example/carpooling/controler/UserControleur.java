package carpooling.example.carpooling.controler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.RestController;

import carpooling.example.carpooling.dto.RegisterUserDto;
import carpooling.example.carpooling.dto.UserDto;
import carpooling.example.carpooling.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;




@RestController
public class UserControleur {
    @Autowired
    UserService userService;
    
    @GetMapping("/user/{id}")
    public UserDto getUser(@PathVariable long id) {
        return userService.getUserById(id);
    }
    
    @PostMapping("/user")
    public RegisterUserDto postUser(@RequestBody RegisterUserDto registerUserDto) {
        userService.addUser(registerUserDto);
        return registerUserDto;
    }

    @PatchMapping("/user/{id}")
    public UserDto patchUser(@RequestBody UserDto userDto,@PathVariable long id){
        userService.updateUser(userDto, id);
        return userDto;
    }
    
      

}
