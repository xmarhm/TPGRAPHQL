package all.tprestgraphql;

import all.tprestgraphql.dao.Center;
import all.tprestgraphql.dao.Etudiant;
import all.tprestgraphql.enums.Genre;
import all.tprestgraphql.repo.CentreRepository;
import all.tprestgraphql.repo.EtudiantRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TprestgraphqlApplication {

    public static void main(String[] args) {
        SpringApplication.run(TprestgraphqlApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(EtudiantRepository etudiantRepository, CentreRepository centreRepository){
        return args -> {
            Center centre1 = Center.builder().nom("Maarif").adresse("Biranzarane").build();
            Center centre2 = Center.builder().nom("Oranges").adresse("Oulfa").build();
            centreRepository.save(centre1);
            centreRepository.save(centre2);

            Etudiant et1 = Etudiant.builder()
                    .nom("Adnani").prenom("Brahim").genre(Genre.Homme).centre(centre1).build();
            etudiantRepository.save(et1);

            Etudiant et2 = Etudiant.builder()
                    .nom("Sara").prenom("Ben").genre(Genre.Femme).centre(centre2).build();
            etudiantRepository.save(et2);
        };
    }
}

