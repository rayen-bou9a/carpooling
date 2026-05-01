package carpooling.example.carpooling.dto;

public class EvaluationDto {
    private String note;
    private String commentaire;

    private Long chauffeurId;
    private Long passagerId;
    private String nomPassager;


    public Long getChauffeurId() {
        return this.chauffeurId;
    }

    public void setChauffeurId(Long chauffeurId) {
        this.chauffeurId = chauffeurId;
    }

    public Long getPassagerId() {
        return this.passagerId;
    }

    public void setPassagerId(Long passagerId) {
        this.passagerId = passagerId;
    }

    public String getNomPassager() {
        return this.nomPassager;
    }

    public void setNomPassager(String nomPassager) {
        this.nomPassager = nomPassager;
    }


    public String getNote() {
        return this.note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getCommentaire() {
        return this.commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

}
