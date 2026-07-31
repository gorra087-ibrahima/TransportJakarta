error id: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Repertoires/TransporteurRepository.java:_empty_/Optional#
file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Repertoires/TransporteurRepository.java
empty definition using pc, found symbol in pc: _empty_/Optional#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 336
uri: file:///C:/gestionApprenant/commune/src/main/java/IgoraDIOUF/gestionmotos/commune/Repertoires/TransporteurRepository.java
text:
```scala
package IgoraDIOUF.gestionmotos.commune.Repertoires;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import IgoraDIOUF.gestionmotos.commune.Entites.Connections;

@Repository
public interface TransporteurRepository extends JpaRepository<Connections, Long> {
Opti@@onal<Connections> findByEmaile(String emaile);
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/Optional#