package Controlleur;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import IgoraDIOUF.gestionmotos.commune.services.MotoJakartaService;
import IgoraDIOUF.gestionmotos.commune.Entites.MotosJakarta;
import  org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import java.util.List;

@RestController
@RequestMapping("/motojakarta")
public class MotojakartaController {
    @Autowired
    private MotoJakartaService motojakartaservice;

    @PostMapping
    public MotosJakarta nouvelleMoto(@RequestBody MotosJakarta moto) {
        return motojakartaservice.ajouterunMoto(moto);
    }

    @GetMapping("/{id}")
    public MotosJakarta  trouverMotoParId(@PathVariable Long id) {
        return motojakartaservice.chercherunMotoParId(id);
    }

    @PutMapping("/{id}")
    public MotosJakarta mettreAJourMoto(@PathVariable Long id, @RequestBody MotosJakarta moto) {
        moto.setIdMoto(id);
        return motojakartaservice.mettreAjourMoto(moto);
    }

    @DeleteMapping("/{id}")
    public void supprimerMoto(@PathVariable Long id) {
        motojakartaservice.supprimerunMoto(id);
    }

    @GetMapping
    public List<MotosJakarta> listerToutesLesMotos() {
        return motojakartaservice.listedesmotos();
    }
}
