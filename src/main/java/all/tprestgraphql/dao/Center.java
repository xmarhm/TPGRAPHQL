package all.tprestgraphql.dao;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity @Data @Builder
@AllArgsConstructor @NoArgsConstructor
public class Center {
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String nom;
    private String adresse;

    @OneToMany(mappedBy = "centre", cascade = CascadeType.ALL)
    private List<Etudiant> listEtudiants;
}
