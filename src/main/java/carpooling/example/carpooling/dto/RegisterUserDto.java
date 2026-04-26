package carpooling.example.carpooling.dto;

import carpooling.example.carpooling.model.Chauffeur;
import carpooling.example.carpooling.model.Passager;

public class RegisterUserDto {
    private String nom;
    private String email;
    private String password;
    private String role;
    private String telephone;   
    private String numeroPermis;

    public RegisterUserDto(){
    }


    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return this.role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getTelephone() {
        return this.telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }


    public String getNumeroPermis() {
        return this.numeroPermis;
    }

    public void setNumeroPermis(String numeroPermis) {
        this.numeroPermis = numeroPermis;
    }


    public Chauffeur registerDtoToChauffeur(RegisterUserDto registerUserDto){
        Chauffeur chauffeur =new Chauffeur();
        chauffeur.setNom(registerUserDto.getNom());
        chauffeur.setEmail(registerUserDto.getEmail());
        chauffeur.setPassword(registerUserDto.getPassword());
        chauffeur.setTelephone(registerUserDto.getTelephone());
        chauffeur.setNumeroPermis(registerUserDto.getNumeroPermis());
        return chauffeur;
    }

    public Passager registerDtoToPassager(RegisterUserDto registerUserDto){
        Passager passager = new Passager();
        passager.setNom(registerUserDto.getNom());
        passager.setEmail(registerUserDto.getEmail());
        passager.setPassword(registerUserDto.getPassword());
        passager.setTelephone(registerUserDto.getTelephone());
        return passager;
    }

}
