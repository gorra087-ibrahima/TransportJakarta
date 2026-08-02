package IgoraDIOUF.gestionmotos.commune.Controleurs;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import IgoraDIOUF.gestionmotos.commune.Entites.Utilisateur;
import IgoraDIOUF.gestionmotos.commune.services.UtilisateurService;
import java.util.List;

@RestController
@RequestMapping("/utilisateurs")
public class UtilisateurControler {

    @Autowired
    private UtilisateurService service;
// postmapping est utilisé pour créer une nouvelle ressource sur le serveur. Il est utilisé pour envoyer des données au serveur afin de créer une nouvelle entité ou ressource. Dans ce cas, il est utilisé pour ajouter un nouvel utilisateur à la base de données.
    @PostMapping
    public Utilisateur ajouterUtilisateur(@RequestBody Utilisateur utilisateur) {
        return service.inscrireUnUtilisateur(utilisateur);
    }

    // de la meme maniere, on utilisera le @GetMapping pour recuperer les utilisateurs de la base de données
    @GetMapping("/{id}")
    public Utilisateur chercherUtilisateur(@PathVariable Long id) {
        return service.rechercherUtilisateurParId(id);
    }
    @GetMapping
    public List<Utilisateur> chercherlesUtilisateurs() {
        return service.chercherTouslesUtilisateurs();
    }

    //Supprimer un utilisateur de la base de données en utilisant son identifiant
    @DeleteMapping("/{id}")
    public void supprimerUtilisateur(@PathVariable Long id) {
        service.supprimerUtilisateur(id);
    }

   @PutMapping("/{id}")
public Utilisateur modifierUtilisateur(@PathVariable Long id,
                                       @RequestBody Utilisateur utilisateur) {

    utilisateur.setIdUtilisateur(id);
    return service.modifierUtilisateur(utilisateur);
}
    
}

