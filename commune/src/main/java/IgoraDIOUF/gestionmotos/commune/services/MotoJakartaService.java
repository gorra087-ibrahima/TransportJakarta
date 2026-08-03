package IgoraDIOUF.gestionmotos.commune.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import IgoraDIOUF.gestionmotos.commune.Entites.MotosJakarta;
import IgoraDIOUF.gestionmotos.commune.Repertoires.MotojakartaRepository;

@Service
public class MotoJakartaService {
    @Autowired
    private MotojakartaRepository motojakartarepository;

    public MotosJakarta ajouterunMoto(MotosJakarta moto) {
        return motojakartarepository.save(moto);
    }

    public MotosJakarta chercherunMotoParId(Long id) {
        return motojakartarepository.findById(id).orElse(null);
    }

    public void supprimerunMoto(Long id) {
        motojakartarepository.deleteById(id);
    }

    public MotosJakarta mettreAjourMoto(MotosJakarta moto) {
        return motojakartarepository.save(moto);
    }

    public List<MotosJakarta> listedesmotos() {
        return motojakartarepository.findAll();
    }

} 
