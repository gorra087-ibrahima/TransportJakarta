error id: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Repertoires/UtilisateurRepository.java:_empty_/List#
file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Repertoires/UtilisateurRepository.java
empty definition using pc, found symbol in pc: _empty_/List#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 409
uri: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Repertoires/UtilisateurRepository.java
text:
```scala
package IgoraDIOUF.gestionmotos.commune.Repertoires;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import IgoraDIOUF.gestionmotos.commune.Entites.Utilisateur;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {
Optional<Utilisateur> findByEmail(String email);
Li@@st<Utilisateur> findByMotDePasse(String motDePasse);
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/List#