package all.tprestgraphql.repo;

import all.tprestgraphql.dao.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EtudiantRepository extends JpaRepository<Etudiant,Long>
{}
