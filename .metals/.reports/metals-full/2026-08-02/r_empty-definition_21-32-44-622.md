error id: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Controleurs/PaiementController.java:_empty_/postMapping#
file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Controleurs/PaiementController.java
empty definition using pc, found symbol in pc: _empty_/postMapping#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 395
uri: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Controleurs/PaiementController.java
text:
```scala
package IgoraDIOUF.gestionmotos.commune.Controleurs;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/paiements")
public class PaiementController {
@Autowired
private PaiementService  servicePaiement;

@post@@Mapping
public PaiementMoto  enregistrerPaiement(@RequestBody PaiementMoto paiement) {
    return servicePaiement.ajouterPaiement(paiement);
}



}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/postMapping#