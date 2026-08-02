package IgoraDIOUF.gestionmotos.commune.Entites;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
//import jakarta.persistence.Table;


@Entity
//@Table(name="connexion")

public class Utilisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long idUtilisateur;
    //@OneToMany
    private String email;
    private  String motDePasse;
    private String role;

    public Utilisateur(){
        
    }

/// constrcuteur
public Utilisateur(Long idUtilisateur, String email, String motDePasse, String role) {
        this.idUtilisateur = idUtilisateur;
        this.email = email;
        this.motDePasse = motDePasse;
        this.role = role;
    }


//declaration des getters et setters

public String getEmail() {
    return email;
}


public void setEmail(String email) {
    this.email = email;
}


public String getMotDePasse() {
    return motDePasse;
}

public void setMotDePasse(String motDePasse) {
    this.motDePasse = motDePasse;
}

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Long getIdUtilisateur() {
        return idUtilisateur;
    }

    public void setIdUtilisateur(Long idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }
    







}
