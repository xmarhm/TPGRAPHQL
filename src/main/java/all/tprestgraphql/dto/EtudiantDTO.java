package all.tprestgraphql.dto;


import all.tprestgraphql.enums.Genre;

public record EtudiantDTO(
        String nom,
        String prenom,
        Genre genre,
        Long centreId
) {}

