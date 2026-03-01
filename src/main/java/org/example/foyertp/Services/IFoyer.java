package org.example.foyertp.Services;

import org.example.foyertp.Entities.Foyer;

import java.util.List;
import java.util.Optional;

public interface IFoyer {
    List<Foyer> retrieveAllFoyers();
    Foyer addFoyer(Foyer f);
    Foyer updateFoyer(Foyer f);
    Foyer retrieveFoyer(long idFoyer);
    void removeFoyer(long idFoyer);

    Optional<Foyer> getFoyerByNom(String nom);              // ✅ Ajouté (Question 2)
    List<Foyer> getFoyersByNomAndCapacite(String nom, Long capaciteMax); // Question 3
}