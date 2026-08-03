package IgoraDIOUF.gestionmotos.commune.Controleurs;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.beans.factory.annotation.Autowired;
import IgoraDIOUF.gestionmotos.commune.services.MotoJakartaService;
import IgoraDIOUF.gestionmotos.commune.Entites.MotosJakarta;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;

@RestController
@RequestMapping("/motojakarta")
public class MotoJakartaController {
    @Autowired
    private MotoJakartaService motoJakartaService;

    @PostMapping
    public MotosJakarta ajouterunMoto(@RequestBody MotosJakarta moto) {
        return motoJakartaService.ajouterunMoto(moto);
    }

    @GetMapping("/{id}")
    public MotosJakarta chercherunMotoParId(@PathVariable Long id) {
        return motoJakartaService.chercherunMotoParId(id);
    }

    @GetMapping
    public java.util.List<MotosJakarta> listedesmotos() {
        return motoJakartaService.listedesmotos();
    }

    @PutMapping("/{id}")
    public MotosJakarta mettreAjourMoto(@PathVariable Long id, @RequestBody MotosJakarta moto) {
        moto.setIdMoto(id);
        return motoJakartaService.mettreAjourMoto(moto);
    }

    @DeleteMapping("/{id}")
    public void supprimerunMoto(@PathVariable Long id) {

}

}