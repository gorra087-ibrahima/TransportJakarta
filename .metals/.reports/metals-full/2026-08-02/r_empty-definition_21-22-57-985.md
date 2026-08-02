error id: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/services/PaiementService.java:_empty_/List#
file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/services/PaiementService.java
empty definition using pc, found symbol in pc: _empty_/List#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 867
uri: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/services/PaiementService.java
text:
```scala
package IgoraDIOUF.gestionmotos.commune.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import IgoraDIOUF.gestionmotos.commune.Entites.PaiementMoto;
import IgoraDIOUF.gestionmotos.commune.Repertoires.PaiementRepository;

@Service
public class PaiementService {

    @Autowired
    private PaiementRepository repositori;

    public PaiementMoto  ajouterPaiement(PaiementMoto paiement) {
        return repositori.save(paiement);
    }
 public PaiementMoto chercherPaiementParId(Long id) {
        return repositori.findById(id).orElse(null);
    }

    public void supprimerPaiement(Long id) {
        repositori.deleteById(id);
    }

    public PaiementMoto modifierPaiement(PaiementMoto paiement) {
        return repositori.save(paiement);
    }

    public Li@@st<PaiementMoto> chercherTouslespaiements(PaiementMoto paiement){
        return repositori.findAll(paiement);
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/List#