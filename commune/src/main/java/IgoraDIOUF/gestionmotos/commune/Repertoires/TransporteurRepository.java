package IgoraDIOUF.gestionmotos.commune.Repertoires;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import IgoraDIOUF.gestionmotos.commune.Entites.Connections;

@Repository
public interface TransporteurRepository extends JpaRepository<Connections, Long> {

}