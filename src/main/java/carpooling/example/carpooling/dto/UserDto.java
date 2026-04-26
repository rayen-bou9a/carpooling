package carpooling.example.carpooling.dto;



public class UserDto {
    private String nom;
    private String telephone;
    private String role;


    public UserDto(){

    }

    public UserDto(String nom,String telephone){
        this.telephone=telephone;
        this.nom=nom;
    }


    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getTelephone() {
        return this.telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }


    public String getRole() {
        return this.role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    
}
