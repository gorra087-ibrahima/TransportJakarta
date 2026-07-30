package IgoraDIOUF.gestionmotos.commune.Entites;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name="connexion")

public class Connections {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long idConnection;
    
    private String emaile;
    private  String motpasse;

    public Connections(){
        
    }

/// constrcuteur
public Connections(Long idConnection, String emaile, String motpasse) {
        this.idConnection = idConnection;
        this.emaile = emaile;
        this.motpasse = motpasse;
    }


//declaration des getters et setters
public Long getIdConnection() {
    return idConnection;
}


public void setIdConnection(Long idConnection) {
    this.idConnection = idConnection;
}


public String getEmaile() {
    return emaile;
}


public void setEmaile(String emaile) {
    this.emaile = emaile;
}


public String getMotpasse() {
    return motpasse;
}

public void setMotpasse(String motpasse) {
    this.motpasse = motpasse;
}
    







}
