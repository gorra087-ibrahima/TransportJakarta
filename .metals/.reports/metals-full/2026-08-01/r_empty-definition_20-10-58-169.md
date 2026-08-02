error id: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Controleurs/UtilisateurControler.java:IgoraDIOUF/gestionmotos/commune/services/UtilisateurService#
file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Controleurs/UtilisateurControler.java
empty definition using pc, found symbol in pc: IgoraDIOUF/gestionmotos/commune/services/UtilisateurService#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 479
uri: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Controleurs/UtilisateurControler.java
text:
```scala
package IgoraDIOUF.gestionmotos.commune.Controleurs;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import IgoraDIOUF.gestionmotos.commune.Entites.Utilisateur;
import IgoraDIOUF.gestionmotos.commune.services.@@UtilisateurService;


@RestController
@RequestMapping("/utilisateurs")
public class UtilisateurControler {

    @Autowired
    private UtilisateurService service;

    @PostMapping
    public Utilisateur ajouterUtilisateur(@RequestBody Utilisateur utilisateur) {
        return service.inscrireUnUtilisateur(utilisateur);
    }

}

```


#### Short summary: 

empty definition using pc, found symbol in pc: IgoraDIOUF/gestionmotos/commune/services/UtilisateurService#