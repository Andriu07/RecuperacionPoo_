package recuPOO_20240349_AndreaSerrano.APIRecuPOO.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import recuPOO_20240349_AndreaSerrano.APIRecuPOO.Entity.ActoresEntity;

@Repository
public interface RepositoryActores extends JpaRepository<ActoresEntity, Long> {
}
