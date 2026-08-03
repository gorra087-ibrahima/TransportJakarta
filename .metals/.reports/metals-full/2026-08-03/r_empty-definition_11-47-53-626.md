error id: file:///C:/gestionApprenant/commune/src/main/java/Controlleur/MotojakartaController.java:_empty_/PathVariable#
file:///C:/gestionApprenant/commune/src/main/java/Controlleur/MotojakartaController.java
empty definition using pc, found symbol in pc: _empty_/PathVariable#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 919
uri: file:///C:/gestionApprenant/commune/src/main/java/Controlleur/MotojakartaController.java
text:
```scala
package Controlleur;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import IgoraDIOUF.gestionmotos.commune.services.MotoJakartaService;
import IgoraDIOUF.gestionmotos.commune.Entites.MotosJakarta;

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
    public MotosJakarta  trouverMotoParId(@PathVa@@riable Long id) {
        return motojakartaservice.chercherunMotoParId(id);
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/PathVariable#