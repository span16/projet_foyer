package org.example.foyertp.Repositories;

import org.example.foyertp.Entities.Foyer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FoyerRepository extends JpaRepository<Foyer, Long> {
    Optional<Foyer> findByNomFoyer(String nomFoyer);

    List<Foyer> findByNomFoyerAndCapaciteFoyerLessThan(String nomFoyer, Long capacite);


}
