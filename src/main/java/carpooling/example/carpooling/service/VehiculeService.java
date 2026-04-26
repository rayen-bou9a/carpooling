package carpooling.example.carpooling.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import carpooling.example.carpooling.dto.VehiculeAddDto;
import carpooling.example.carpooling.model.Chauffeur;
import carpooling.example.carpooling.model.Vehicule;
import carpooling.example.carpooling.repository.ChauffeurRepository;
import carpooling.example.carpooling.repository.VehiculeRepository;


@Service
public class VehiculeService {
    @Autowired
    VehiculeRepository vehiculeRepository;

    @Autowired
    ChauffeurRepository chauffeurRepository;

    public void addVehicule(Long id,VehiculeAddDto vehiculeAddDto){
        Vehicule vehicule=vehiculAddDtoToVehicule(vehiculeAddDto);
        Chauffeur chauffeur = chauffeurRepository.findById(id).get();
        vehicule.setChauffeur(chauffeur);
        vehiculeRepository.save(vehicule);

    } 

    public void updateVehicule(Long id,VehiculeAddDto vehiculeAddDto){
        Vehicule vehicule= vehiculeRepository.findById(id).get();
        if (vehiculeAddDto.getCapaciteBagages() != null) {
            vehicule.setCapaciteBagages(vehiculeAddDto.getCapaciteBagages());
        }
        if (vehiculeAddDto.getCouleur() != null) {
            vehicule.setCouleur(vehiculeAddDto.getCouleur());
        }
        if (vehiculeAddDto.getMarque() != null) {
            vehicule.setMarque(vehiculeAddDto.getMarque());
        }
        if (vehiculeAddDto.getMatricule() != null) {
            vehicule.setMatricule(vehiculeAddDto.getMatricule());
        }
        if (vehiculeAddDto.getModele() != null) {
            vehicule.setModele(vehiculeAddDto.getModele());
        }
        if (vehiculeAddDto.getNombrePlaces() != null) {
            vehicule.setNombrePlaces(vehiculeAddDto.getNombrePlaces());
        }
        vehiculeRepository.save(vehicule);
    }

    public void deleteVehicule(Long id){
        vehiculeRepository.deleteById(id);
    }

    public List<VehiculeAddDto> getAllVehicules(Long id){
        return listVehiculeToListVehiculeAddDto(chauffeurRepository.findById(id).get().getVehicules());
    }

    public VehiculeAddDto getVehicule(Long id){
        return vehiculToVehiculAddDto(vehiculeRepository.findById(id).get());
    }



    //function//
    public Vehicule vehiculAddDtoToVehicule(VehiculeAddDto vehiculeAddDto){
        Vehicule vehicule=new Vehicule();
        vehicule.setMarque(vehiculeAddDto.getMarque());
        vehicule.setModele(vehiculeAddDto.getModele());
        vehicule.setCouleur(vehiculeAddDto.getCouleur());
        vehicule.setMatricule(vehiculeAddDto.getMatricule());
        vehicule.setNombrePlaces(vehiculeAddDto.getNombrePlaces());
        vehicule.setCapaciteBagages(vehiculeAddDto.getCapaciteBagages());
        return vehicule;
    }

    public VehiculeAddDto vehiculToVehiculAddDto(Vehicule vehicule){
        VehiculeAddDto vehiculeAddDto = new VehiculeAddDto();
        vehiculeAddDto.setMarque(vehicule.getMarque());
        vehiculeAddDto.setModele(vehicule.getModele());
        vehiculeAddDto.setCouleur(vehicule.getCouleur());
        vehiculeAddDto.setMatricule(vehicule.getMatricule());
        vehiculeAddDto.setNombrePlaces(vehicule.getNombrePlaces());
        vehiculeAddDto.setCapaciteBagages(vehicule.getCapaciteBagages());
        vehiculeAddDto.setId(vehicule.getId());
        return vehiculeAddDto;
     }

     public List<VehiculeAddDto> listVehiculeToListVehiculeAddDto(List<Vehicule> list){
        List<VehiculeAddDto> listDto = new ArrayList<>();
        for(int i=0;i<list.size();i++){
            listDto.add(vehiculToVehiculAddDto(list.get(i)));
        }
        return listDto;
     }

}
