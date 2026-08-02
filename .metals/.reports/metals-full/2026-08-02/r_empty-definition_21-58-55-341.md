error id: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Controleurs/PaiementController.java:_empty_/PaiementService#
file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Controleurs/PaiementController.java
empty definition using pc, found symbol in pc: _empty_/PaiementService#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 794
uri: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Controleurs/PaiementController.java
text:
```scala
package IgoraDIOUF.gestionmotos.commune.Controleurs;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import IgoraDIOUF.gestionmotos.commune.Entites.PaiementMoto;

@RestController
@RequestMapping("/paiements")
public class PaiementController {
@Autowired
private PaiementSe@@rvice  servicePaiement;

@PostMapping
public PaiementMoto  enregistrerPaiement(@RequestBody PaiementMoto paiement) {
    return servicePaiement.ajouterPaiement(paiement);
}

@GetMapping("/{id}")
public PaiementMoto obtenirPaiement(@PathVariable Long id) {
    return servicePaiement.chercherPaiementParId(id);
}

@GetMapping
public List<PaiementMoto> obtenirTousLesPaiements() {
    return servicePaiement.chercherTouslespaiements();
}

@PutMapping("/{id}")

public PaiementMoto  modifierunpaiement(@PathVariable Long id, @RequestBody PaiementMoto paiement) {
    paiement.setIdPaiement(id);
    return servicePaiement.modifierPaiement(paiement)

}


@DeleteMapping("/{id}")
public void supprimerPaiement(@PathVariable Long id) {
    servicePaiement.supprimerPaiement(id);
}


}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/PaiementService#