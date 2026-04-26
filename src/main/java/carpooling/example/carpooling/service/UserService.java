package carpooling.example.carpooling.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import carpooling.example.carpooling.model.Chauffeur;
import carpooling.example.carpooling.model.Passager;
import carpooling.example.carpooling.model.User;
import carpooling.example.carpooling.model.enums.StatutUser;
import carpooling.example.carpooling.repository.UserRepository;
import carpooling.example.carpooling.dto.RegisterUserDto;
import carpooling.example.carpooling.dto.UserDto;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepo;

    public void addUser(RegisterUserDto registerUserDto){
        if(registerUserDto.getRole().equals("chauffeur")){
            Chauffeur chauffeur =new Chauffeur();
            chauffeur = registerUserDto.registerDtoToChauffeur(registerUserDto);
            chauffeur.setStatut(StatutUser.ACTIF);
            userRepo.save(chauffeur);
        }else if (registerUserDto.getRole().equals("passager")) {
                Passager passager =new Passager();
                passager=registerUserDto.registerDtoToPassager(registerUserDto);
                passager.setStatut(StatutUser.ACTIF);
                userRepo.save(passager);
            }
        
    }

    public void updateUser(UserDto userDto,long id){
        User user = userRepo.findById(id).get();
        if (userDto.getNom()!=null){
            user.setNom(userDto.getNom());
        }
        if (userDto.getTelephone()!=null) {
            user.setTelephone(userDto.getTelephone());
        }
        userRepo.save(user);


    }
    
    public UserDto getUserById(long id){
        return userToUserDto(userRepo.findById(id).get());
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
