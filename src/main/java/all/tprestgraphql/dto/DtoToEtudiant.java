package all.tprestgraphql.dto;


import all.tprestgraphql.dao.Center;
import all.tprestgraphql.dao.Etudiant;
import all.tprestgraphql.repo.CentreRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DtoToEtudiant {
    @Autowired private CentreRepository centreRepository;

    public void toEtudiant(Etudiant et, EtudiantDTO dto) {
        if (dto == null) return;
        Center centre = centreRepository.findById(dto.centreId()).orElse(null);
        BeanUtils.copyProperties(dto, et, "centre");
        et.setCentre(centre);
    }
}

