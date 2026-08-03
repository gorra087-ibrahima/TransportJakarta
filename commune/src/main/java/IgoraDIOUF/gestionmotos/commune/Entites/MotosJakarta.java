package IgoraDIOUF.gestionmotos.commune.Entites;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;
//import jakarta.persistence.Table;

@Entity
//@Table(name = "moto")
public class MotosJakarta extends Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMoto;

    private String matricule;
    private String marque;
    private String modele;
    private LocalDate dateAchat;
    private LocalDate dateMiseEnCirculation;
    private  String prenomConducteur;
    private  String nomConducteur;

    public MotosJakarta() {}

    public MotosJakarta(String matricule, String marque, String modele, LocalDate dateAchat, LocalDate dateMiseEnCirculation, String prenomConducteur, String nomConducteur) {
        this.matricule = matricule;
        this.marque = marque;
        this.modele = modele;
        this.dateAchat = dateAchat;
        this.dateMiseEnCirculation = dateMiseEnCirculation;
        this.prenomConducteur = prenomConducteur;
        this.nomConducteur = nomConducteur;
    }

    
    public Long getIdMoto() {
        return idMoto;
    }

    public void setIdMoto(Long idMoto) {
        this.idMoto = idMoto;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public LocalDate getDateAchat() {
        return dateAchat;
    }

    public void setDateAchat(LocalDate dateAchat) {
        this.dateAchat = dateAchat;
    }

    public LocalDate getDateMiseEnCirculation() {
        return dateMiseEnCirculation;
    }

    public void setDateMiseEnCirculation(LocalDate dateMiseEnCirculation) {
        this.dateMiseEnCirculation = dateMiseEnCirculation;
    }

    public String getPrenomConducteur() {
        return prenomConducteur;
    }

    public void setPrenomConducteur(String prenomConducteur) {
        this.prenomConducteur = prenomConducteur;
    }

    public String getNomConducteur() {
        return nomConducteur;
    }

    public void setNomConducteur(String nomConducteur) {
        this.nomConducteur = nomConducteur;
    }


}

    
