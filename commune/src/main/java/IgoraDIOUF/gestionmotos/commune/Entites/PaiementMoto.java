package IgoraDIOUF.gestionmotos.commune.Entites;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

@Entity
//@Table(name = "payement")
public class PaiementMoto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPaiement;


    @NotBlank(message = "Ce champ est obligatoire")
    private String prenomTransporteur;

    @NotBlank(message = "Ce champ est obligatoire")
    private String nomTransporteur;

    @NotNull(message = "Ce champ est obligatoire")
    @Positive(message = "le Montant doit etre superieur à zero")
    private Double montantPaiement;

    @NotBlank(message = "Ce champ est obligatoire")
    @Pattern(regexp = "^[0-9]{9}$", message = "Numero incorrect")
    private String telephoneTransporteur;

    @NotBlank(message = "Ce champ est obligatoire")
    private String prenomAgent;

    @NotBlank(message = "Ce champ est obligatoire")
    private String nomAgent;

    @NotNull(message = "Ce champ est obligatoire")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate datePaiement;

    public PaiementMoto() {
    }

    public PaiementMoto(String telephoneTransporteur, LocalDate datePaiement, Long idPaiement, Double montantPaiement, String nomAgent, String nomTransporteur, String prenomAgent, String prenomTransporteur) {
        this.telephoneTransporteur = telephoneTransporteur;
        this.datePaiement = datePaiement;
        this.idPaiement = idPaiement;
        this.montantPaiement = montantPaiement;
        this.nomAgent = nomAgent;
        this.nomTransporteur = nomTransporteur;
        this.prenomAgent = prenomAgent;
        this.prenomTransporteur = prenomTransporteur;
    }

    public Long getIdPaiement() {
        return idPaiement;
    }

    public void setIdPaiement(Long idPaiement) {
        this.idPaiement = idPaiement;
    }

    public String getPrenomTransporteur() {
        return prenomTransporteur;
    }

    public void setPrenomTransporteur(String prenomTransporteur) {
        this.prenomTransporteur = prenomTransporteur;
    }

    public String getNomTransporteur() {
        return nomTransporteur;
    }

    public void setNomTransporteur(String nomTransporteur) {
        this.nomTransporteur = nomTransporteur;
    }

    public Double getMontantPaiement() {
        return montantPaiement;
    }

    public void setMontantPaiement(Double montantPaiement) {
        this.montantPaiement = montantPaiement;
    }

    public String getTelephoneTransporteur() {
        return telephoneTransporteur;
    }

    public void setTelephoneTransporteur(String telephoneTransporteur) {
        this.telephoneTransporteur = telephoneTransporteur;
    }

    public String getPrenomAgent() {
        return prenomAgent;
    }

    public void setPrenomAgent(String prenomAgent) {
        this.prenomAgent = prenomAgent;
    }

    public String getNomAgent() {
        return nomAgent;
    }

    public void setNomAgent(String nomAgent) {
        this.nomAgent = nomAgent;
    }

    public LocalDate getDatePaiement() {
        return datePaiement;
    }

    public void setDatePaiement(LocalDate datePaiement) {
        this.datePaiement = datePaiement;
    }


    



}