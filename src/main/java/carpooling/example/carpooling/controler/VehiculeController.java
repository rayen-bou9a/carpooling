package carpooling.example.carpooling.controler;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;


import carpooling.example.carpooling.dto.VehiculeAddDto;
import carpooling.example.carpooling.service.VehiculeService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;






@RestController
public class VehiculeController {
    @Autowired
    VehiculeService vehiculeService;

    @PostMapping("chauffeur/{id}/vehiculs")
    public void addVehicule(@RequestBody VehiculeAddDto vehiculeAddDto,@PathVariable Long id) {
        vehiculeService.addVehicule(id,vehiculeAddDto);
    }
    

    @GetMapping("/chauffeur/{id}/vehiculs")
    public List<VehiculeAddDto> getAllVehicules(@PathVariable Long id) {
        return vehiculeService.getAllVehicules(id);
    }
  
    @GetMapping("/vehicul/{id}")
    public VehiculeAddDto getVehicule(@PathVariable Long id) {
        return vehiculeService.getVehicule(id);
    }

    @PatchMapping("/vehicul/{id}")
    public void updateVehicule(@PathVariable Long id, @RequestBody VehiculeAddDto vehiculeAddDto) {
        vehiculeService.updateVehicule(id, vehiculeAddDto);
    }

   @DeleteMapping ("/vehicul/{id}")
   public void deleteVehicule(@PathVariable Long id){
        vehiculeService.deleteVehicule(id);
   }


    

    

}
