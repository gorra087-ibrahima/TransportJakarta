error id: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Entites/PayementMoto.java:_empty_/NotNull#
file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Entites/PayementMoto.java
empty definition using pc, found symbol in pc: _empty_/NotNull#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 512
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
import jakarta.persistence.validation.constraints.NotNull;

@Entity
@Table(name = "payement")
public class PayementMoto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPaiement;

    @NotNul@@l(message = "Le montant du paiement ne peut pas être nul")
    private Double montantPaiement;

    @NotNull(message = "Le prénom du transporteur ne peut pas être nul")
    private String prenomTransporteur;
    
    private String nomTransporteur;
    private LocalDate datePaiement;
    private String prenomAgent;
    private String nomAgent;

    public PayementMoto() {
    }

}
```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/NotNull#