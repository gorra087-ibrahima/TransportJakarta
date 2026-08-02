error id: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Entites/PayementMoto.java:jakarta/validation/constraints/Pattern#
file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Entites/PayementMoto.java
empty definition using pc, found symbol in pc: jakarta/validation/constraints/Pattern#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 364
uri: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Entites/PayementMoto.java
text:
```scala
package IgoraDIOUF.gestionmotos.commune.Entites;

import java.time.LocalDate;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
//import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.@@Pattern;

@Entity
//@Table(name = "payement")
public class PayementMoto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPaiement;


    @NotNull(message = "Ce champ est obligatoire")
    private String prenomTransporteur;

    @NotNull(message = "Ce champ est obligatoire")  
    private String nomTransporteur;

    @NotNull(message = "Ce champ est obligatoire")
    private Double montantPaiement;

    
    @Pattern(regexp = "^[0-9]{9}$", message = "Numero incorrect")
    private String telephoneTransporteur;

    @NotNull(message = "Ce champ est obligatoire")
    private String prenomAgent;

    @NotNull(message = "Ce champ est obligatoire")
    private String nomAgent;

    @NotNull(message = "Ce champ est obligatoire")
    private LocalDate datePaiement;

    public PayementMoto() {
    }

    public PayementMoto(String telephoneTransporteur, LocalDate datePaiement, Long idPaiement, Double montantPaiement, String nomAgent, String nomTransporteur, String prenomAgent, String prenomTransporteur) {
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
```


#### Short summary: 

empty definition using pc, found symbol in pc: jakarta/validation/constraints/Pattern#