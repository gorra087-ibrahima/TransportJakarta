package IgoraDIOUF.gestionmotos.commune.Entites;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepertoirConnexion extends JpaRepository<Utilisateur, Long> {

}
