package IgoraDIOUF.gestionmotos.commune.Repertoires;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import IgoraDIOUF.gestionmotos.commune.Entites.PaiementMoto;

@Repository
public interface PaiementRepository extends JpaRepository<PaiementMoto, Long>{

}
