error id: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Repertoires/TransporteurRepository.java:_empty_/Utilisateurs#
file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Repertoires/TransporteurRepository.java
empty definition using pc, found symbol in pc: _empty_/Utilisateurs#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 423
uri: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Repertoires/TransporteurRepository.java
text:
```scala
package IgoraDIOUF.gestionmotos.commune.Repertoires;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import IgoraDIOUF.gestionmotos.commune.Entites.Utilisateurs;

@Repository
public interface TransporteurRepository extends JpaRepository<Utilisateurs, Long> {
Optional<Utilisateurs> findByEmail(String email);
OPtional<Uti@@lisateurs> Save(connexion);
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/Utilisateurs#