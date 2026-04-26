package carpooling.example.carpooling.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import carpooling.example.carpooling.dto.UserDto;
import carpooling.example.carpooling.model.Chauffeur;
import carpooling.example.carpooling.model.Passager;
import carpooling.example.carpooling.model.User;
import carpooling.example.carpooling.model.enums.StatutUser;
import carpooling.example.carpooling.repository.UserRepository;

import java.util.ArrayList;

@Service
public class AdminService {
    @Autowired
    private UserRepository userRepository;

    public List<UserDto> getAllUsers(){
        List<User> list = new ArrayList<>();
        list=userRepository.findAll();
        return ListToDto(list);
    }

    public void deleteUser(Long id){
        userRepository.deleteById(id);
    }

    public void suspendUser(Long id){
        User user = userRepository.findById(id).get();
        user.setStatut(StatutUser.SUSPENDU);
        userRepository.save(user);
    }

    public void blockUser(Long id){
        User user = userRepository.findById(id).get();
        user.setStatut(StatutUser.BLOQUE);
        userRepository.save(user);
    }

    public void reactivateUser(Long id){
        User user = userRepository.findById(id).get();
        user.setStatut(StatutUser.ACTIF);
        userRepository.save(user);
    }


    //functions//
    public List<UserDto> ListToDto(List<User> l){
        List<UserDto> lDto = new ArrayList<>();
        for(int i=0;i<l.size();i++){
            lDto.add(userToUserDto(l.get(i)));
        }
        return lDto;

    }

    public UserDto userToUserDto(User user){
        UserDto userDto = new UserDto();
        userDto.setNom(user.getNom());
        userDto.setTelephone(user.getTelephone());
        if(user instanceof Chauffeur){
            userDto.setRole("chauffeur");
        }else if(user instanceof Passager){
            userDto.setRole("passager");
        }
        return userDto;
    }
}
