error id: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/Controleurs/UtilisateurControler.java:_empty_/RequestBody#
file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/Controleurs/UtilisateurControler.java
empty definition using pc, found symbol in pc: _empty_/RequestBody#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 644
uri: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/Controleurs/UtilisateurControler.java
text:
```scala
package IgoraDIOUF.gestionmotos.Controleurs;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import IgoraDIOUF.gestionmotos.commune.Entites.Utilisateur;
import IgoraDIOUF.gestionmotos.services.UtilisateurService;


@RestController
@RequestMapping("/utilisateur")
public class UtilisateurControler {

    @ Autowired
    private UtilisateurService  service;

    @PostMapping
    public Utilisateur  ajouterUtilisateur(@Req@@uestBody Utilisateur utilisateur) {
        return service.inscrireUnUtilisateur(utilisateur);
    }



}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/RequestBody#