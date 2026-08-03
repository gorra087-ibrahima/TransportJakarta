error id: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Entites/MotosJakarta.java:_empty_/LocalDate#
file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Entites/MotosJakarta.java
empty definition using pc, found symbol in pc: _empty_/LocalDate#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 527
uri: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Entites/MotosJakarta.java
text:
```scala
package IgoraDIOUF.gestionmotos.commune.Entites;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
    private Loca@@lDate dateAchat;
    private LocalDate dateMiseEnCirculation;
    private  String prenomConducteur;
    private  String nomConducteur;

    public MotosJakarta() {
    }

    public MotosJakarta(String matricule, String marque, String modele, LocalDate dateAchat, LocalDate dateMiseEnCirculation, String prenomConducteur, String nomConducteur) {
        this.matricule = matricule;
        this.marque = marque;
        this.modele = modele;
        this.dateAchat = dateAchat;
        this.dateMiseEnCirculation = dateMiseEnCirculation;
        this.prenomConducteur = prenomConducteur;
        this.nomConducteur = nomConducteur;
    }
}

    

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/LocalDate#