package all.tprestgraphql.dao;


import all.tprestgraphql.enums.Genre;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity @Data @Builder
@AllArgsConstructor @NoArgsConstructor
@Table(name="etudiants")
public class Etudiant {
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name="nom_etudiant", nullable=false)
    private String nom;

    @Column(name="prenom_etudiant")
    private String prenom;

    @Enumerated(EnumType.STRING)
    private Genre genre;

    @ManyToOne @NotNull
    @JoinColumn(name="centre_id")
    private Center centre;
}
