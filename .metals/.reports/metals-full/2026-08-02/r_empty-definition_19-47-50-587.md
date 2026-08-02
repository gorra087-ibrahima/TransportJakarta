error id: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Entites/PayementMoto.java:_empty_/LocalDate#
file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Entites/PayementMoto.java
empty definition using pc, found symbol in pc: _empty_/LocalDate#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 506
uri: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Entites/PayementMoto.java
text:
```scala
package IgoraDIOUF.gestionmotos.commune.Entites;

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
    private int numeroPaiement;

    private String prenomTransporteur;
    private String nomTransporteur;
    private Loca@@lDate datePaiement;
    private String prenomAgent;
    private String nomAgent;

    public PayementMoto() {
    }

    public PayementMoto(String datePaiement, String nomTransporteur, String nomAgent, int numeroPaiement,
                        String prenomTransporteur, String prenomAgent) {
        this.datePaiement = datePaiement;
        this.nomTransporteur = nomTransporteur;
        this.nomAgent = nomAgent;
        this.numeroPaiement = numeroPaiement;
        this.prenomTransporteur = prenomTransporteur;
        this.prenomAgent = prenomAgent;
    }

    public int getNumeroPaiement() {
        return numeroPaiement;
    }

    public void setNumeroPaiement(int numeroPaiement) {
        this.numeroPaiement = numeroPaiement;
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

    public String getDatePaiement() {
        return datePaiement;
    }

    public void setDatePaiement(String datePaiement) {
        this.datePaiement = datePaiement;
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
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/LocalDate#