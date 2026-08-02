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
private PaiementService  servicepaiement;

@PostMapping
public PaiementMoto  enregistrerPaiement(@RequestBody PaiementMoto paiement) {
    return servicepaiement.ajouterPaiement(paiement);
}

@GetMapping("/{id}")
public PaiementMoto obtenirPaiement(@PathVariable Long id) {
    return servicepaiement.chercherPaiementParId(id);
}

@GetMapping
public List<PaiementMoto> obtenirTousLesPaiements() {
    return servicepaiement.chercherTouslespaiements();
}

@PutMapping("/{id}")
public PaiementMoto  modifierunpaiement(@PathVariable Long id, @RequestBody PaiementMoto paiement) {
    paiement.setIdPaiement(id);
    return servicepaiement.modifierPaiement(paiement);

}


@DeleteMapping("/{id}")
public void supprimerPaiement(@PathVariable Long id) {
    servicepaiement.supprimerPaiement(id);
}


}
