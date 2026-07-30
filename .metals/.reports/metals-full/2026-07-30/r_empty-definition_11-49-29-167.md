error id: file:///C:/gestionApprenant/commune/src/main/java/Entites/InscriptionMoto.java:_empty_/Column#unique#
file:///C:/gestionApprenant/commune/src/main/java/Entites/InscriptionMoto.java
empty definition using pc, found symbol in pc: _empty_/Column#unique#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 587
uri: file:///C:/gestionApprenant/commune/src/main/java/Entites/InscriptionMoto.java
text:
```scala
package Entites;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="inscription")
public class InscriptionMoto {
    
//Declaration des variables
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long numeroInscription;

@Column(nullable=false)
    private String nom;

    @Column(nullable=false)
    private String prenoms;
    @Column(nullable=false, uni@@que=true)
    private String Telephone;
    private String numcarte;
    private String adresse;
    private String quartier;
    private String Numeromoto;
    private String photo;
    private String dateinscription;
    private String statut;
    private String IdTransport;
    //private String emailInscription;
   // private String motpasseInscrition;


    //Declaration du constructeur sans arguments
public InscriptionMoto() {}


    public InscriptionMoto(String IdTransport, int NumeroInscription, String Numeromoto, String Telephone, String adresse, String dateinscription, String nom, String numcarte, String photo, String prenoms, String quartier, String statut) {
        this.IdTransport = IdTransport;
        this.NumeroInscription = NumeroInscription;
        this.Numeromoto = Numeromoto;
        this.Telephone = Telephone;
        this.adresse = adresse;
        this.dateinscription = dateinscription;
        this.nom = nom;
        this.numcarte = numcarte;
        this.photo = photo;
        this.prenoms = prenoms;
        this.quartier = quartier;
        this.statut = statut;
    }

    //declaration des getters et setters
    
    public int getNumeroInscription() {
        return NumeroInscription;
    }

    public void setNumeroInscription(int NumeroInscription) {
        this.NumeroInscription = NumeroInscription;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenoms() {
        return prenoms;
    }

    public void setPrenoms(String prenoms) {
        this.prenoms = prenoms;
    }

    public String getTelephone() {
        return Telephone;
    }

    public void setTelephone(String Telephone) {
        this.Telephone = Telephone;
    }

    public String getNumcarte() {
        return numcarte;
    }

    public void setNumcarte(String numcarte) {
        this.numcarte = numcarte;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getQuartier() {
        return quartier;
    }

    public void setQuartier(String quartier) {
        this.quartier = quartier;
    }

    public String getNumeromoto() {
        return Numeromoto;
    }

    public void setNumeromoto(String Numeromoto) {
        this.Numeromoto = Numeromoto;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String getDateinscription() {
        return dateinscription;
    }

    public void setDateinscription(String dateinscription) {
        this.dateinscription = dateinscription;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getIdTransport() {
        return IdTransport;
    }

    public void setIdTransport(String IdTransport) {
        this.IdTransport = IdTransport;
    }
    

}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/Column#unique#