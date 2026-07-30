error id: file:///C:/gestionApprenant/commune/src/main/java/Entites/InscriptionMoto.java:jakarta/persistence/Column#
file:///C:/gestionApprenant/commune/src/main/java/Entites/InscriptionMoto.java
empty definition using pc, found symbol in pc: jakarta/persistence/Column#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 45
uri: file:///C:/gestionApprenant/commune/src/main/java/Entites/InscriptionMoto.java
text:
```scala
package Entites;
import jakarta.persistence.@@Column;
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

    @Column(nullable=false, unique=true)
    private String telephone;

     @Column(nullable=false, unique=true)
    private String numCarte;
    private String adresse;
    private String quartier;

    @Column(nullable=false, unique=true)
    private String numeroMoto;

    @Column(nullable=false)
    private String photo;

    @Column(nullable=false)
    private String dateInscription;

    @Column(nullable=false)
    private String statut;

    @Column(nullable=false, unique=true)
    private Long idTransport;
    //private String emailInscription;
   // private String motpasseInscrition;


    //Declaration du constructeur sans arguments
public InscriptionMoto() {}


    public InscriptionMoto(Long idTransport, Long numeroInscription, String numeroMoto, String telephone, String adresse, String dateInscription, String nom, String numCarte, String photo, String prenoms, String quartier, String statut) {
        this.idTransport = idTransport;
        this.numeroInscription = numeroInscription;
        this.numeroMoto = numeroMoto;
        this.telephone = telephone;
        this.adresse = adresse;
        this.dateInscription = dateInscription;
        this.nom = nom;
        this.numCarte = numCarte;
        this.photo = photo;
        this.prenoms = prenoms;
        this.quartier = quartier;
        this.statut = statut;
    }

    //declaration des getters et setters
    
    public Long getNumeroInscription() {
        return numeroInscription;
    }

    public void setNumeroInscription(Long numeroInscription) {
        this.numeroInscription = numeroInscription;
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
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getNumcarte() {
        return numCarte;
    }

    public void setNumcarte(String numCarte) {
        this.numCarte = numCarte;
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
        return numeroMoto;
    }

    public void setNumeromoto(String numeroMoto) {
        this.numeroMoto = numeroMoto;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String getDateinscription() {
        return dateInscription;
    }

    public void setDateinscription(String dateInscription) {
        this.dateInscription = dateInscription;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getidTransport() {
        return idTransport;
    }

    public void setIdTransport(Long idTransport) {
        this.idTransport = idTransport;
    }
    

}

```


#### Short summary: 

empty definition using pc, found symbol in pc: jakarta/persistence/Column#