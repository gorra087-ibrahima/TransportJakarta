package IgoraDIOUF.gestionmotos.commune.services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import IgoraDIOUF.gestionmotos.commune.Entites.Utilisateur;
import IgoraDIOUF.gestionmotos.commune.Repertoires.UtilisateurRepository;
import java.util.List;


@Service
public class UtilisateurService {
    @Autowired
    private  UtilisateurRepository   repertoire;

    // Pour ajouter un utilisateur dans la base de données
    public Utilisateur inscrireUnUtilisateur(Utilisateur utilisateur) {
        return repertoire.save(utilisateur);
    }



     // rechercher un utilisateur par son identifiant
  public Utilisateur rechercherUtilisateurParId(Long id) {
        return repertoire.findById(id).orElse(null);
    }


// Pour modifier un utilisateur dans la base de données
    public Utilisateur  modifierUtilisateur(Utilisateur utilisateur) {
        return repertoire.save(utilisateur);
    }

// supprimer un utilisateur de la base de données en utilisant son identifiant
    public void supprimerUtilisateur(Long id) {
        repertoire.deleteById(id);
    }

   
    // determiner le nombre d'utilisateurs dans la base de données
    
    
 // rechercher un utilisateur par son identifiant
  public List <Utilisateur> chercherTouslesUtilisateurs() {
        return repertoire.findAll();
    }

    // compter les utilisateurs dans la base de données
    public long compterUtilisateurs() {
        return repertoire.count();
    }

}