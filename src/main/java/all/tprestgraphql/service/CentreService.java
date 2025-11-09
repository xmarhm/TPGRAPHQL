package all.tprestgraphql.service;



import all.tprestgraphql.dao.Center;
import all.tprestgraphql.repo.CentreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CentreService {
    @Autowired private CentreRepository centreRepository;

    public List<Center> centres() { return centreRepository.findAll(); }
    public Center getCentre(long id) { return centreRepository.findById(id).orElse(null); }
}

