package IgoraDIOUF.gestionmotos.commune.Repertoires;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import IgoraDIOUF.gestionmotos.commune.Entites.MotosJakarta;


@Repository
public interface MotojakartaRepository extends JpaRepository<MotosJakarta, Long>{
    
 }

