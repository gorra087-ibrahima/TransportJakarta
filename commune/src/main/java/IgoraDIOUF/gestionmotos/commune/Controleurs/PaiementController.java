package IgoraDIOUF.gestionmotos.commune.Controleurs;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import IgoraDIOUF.gestionmotos.commune.Entites.PaiementMoto;
import IgoraDIOUF.gestionmotos.commune.services.PaiementService;

@RestController
@RequestMapping("/paiements")
public class PaiementController {

    @Autowired
    private PaiementService paiementService;

    @PostMapping
    public PaiementMoto enregistrerPaiement(@Valid @RequestBody PaiementMoto paiement) {
        return paiementService.ajouterPaiement(paiement);
    }

    @GetMapping("/{id}")
    public PaiementMoto obtenirPaiement(@PathVariable Long id) {
        return paiementService.chercherPaiementParId(id);
    }

    @GetMapping
    public List<PaiementMoto> obtenirTousLesPaiements() {
        return paiementService.chercherTouslespaiements();
    }

    @PutMapping("/{id}")
    public PaiementMoto modifierUnPaiement(@PathVariable Long id, @Valid @RequestBody PaiementMoto paiement) {
        paiement.setIdPaiement(id);
        return paiementService.modifierPaiement(paiement);
    }

    @DeleteMapping("/{id}")
    public void supprimerPaiement(@PathVariable Long id) {
        paiementService.supprimerPaiement(id);
    }
}
