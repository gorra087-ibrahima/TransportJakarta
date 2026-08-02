error id: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Entites/PayementMoto.java:_empty_/Pattern#
file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Entites/PayementMoto.java
empty definition using pc, found symbol in pc: _empty_/Pattern#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 722
uri: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Entites/PayementMoto.java
text:
```scala
package IgoraDIOUF.gestionmotos.commune.Entites;

import java.time.LocalDate;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "payement")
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

    @Pa@@ttern(regexp = "^[0-9]{9}$", message="Numero incorect")
    private  Long TelephoneTransporteur;
    @NotNull(message = "Ce champ est obligatoire")
    private String prenomAgent;

    @NotNull(message = "Ce champ est obligatoire")
    private String nomAgent;

    @NotNull(message = "Ce champ est obligatoire")
    private LocalDate datePaiement;

    public PayementMoto() {
    }

    public PayementMoto(Long TelephoneTransporteur, LocalDate datePaiement, Long idPaiement, Double montantPaiement, String nomAgent, String nomTransporteur, String prenomAgent, String prenomTransporteur) {
        this.TelephoneTransporteur = TelephoneTransporteur;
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

    public Long getTelephoneTransporteur() {
        return TelephoneTransporteur;
    }

    public void setTelephoneTransporteur(Long TelephoneTransporteur) {
        this.TelephoneTransporteur = TelephoneTransporteur;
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

empty definition using pc, found symbol in pc: _empty_/Pattern#