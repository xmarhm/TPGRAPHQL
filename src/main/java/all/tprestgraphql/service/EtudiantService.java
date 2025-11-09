package all.tprestgraphql.service;

import all.tprestgraphql.dao.Etudiant;
import all.tprestgraphql.dto.DtoToEtudiant;
import all.tprestgraphql.dto.EtudiantDTO;
import all.tprestgraphql.repo.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EtudiantService {
    @Autowired private DtoToEtudiant dtoToEtudiant;
    @Autowired private EtudiantRepository etudiantRepository;

    public List<Etudiant> getStudents() {
        return etudiantRepository.findAll();
    }

    public Etudiant getEtudiant(Long id) {
        return etudiantRepository.findById(id).orElse(null);
    }

    public Etudiant addEtudiant(EtudiantDTO etudiantDTO) {
        Etudiant et = new Etudiant();
        dtoToEtudiant.toEtudiant(et, etudiantDTO);
        return etudiantRepository.save(et);
    }

    public Etudiant updateEtudiant(Long id, EtudiantDTO etudiantDTO) {
        return etudiantRepository.findById(id).map(et -> {
            dtoToEtudiant.toEtudiant(et, etudiantDTO);
            return etudiantRepository.save(et);
        }).orElse(null);
    }

    public String deleteEtudiant(Long id) {
        return etudiantRepository.findById(id).map(et -> {
            etudiantRepository.deleteById(id);
            return String.format("l'étudiant %s est bien supprimé !", id);
        }).orElse(String.format("l'étudiant %s n'existe pas !", id));
    }
}

