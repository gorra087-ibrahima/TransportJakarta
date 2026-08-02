package IgoraDIOUF.gestionmotos.commune.services;

import java.util.List;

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

    public List<PaiementMoto> chercherTouslespaiements(PaiementMoto paiement){
        return repositori.findAll();
    }
}
