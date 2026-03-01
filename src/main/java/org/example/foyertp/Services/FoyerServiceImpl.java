package org.example.foyertp.Services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.foyertp.Entities.Foyer;
import org.example.foyertp.Repositories.BlocRepository;
import org.example.foyertp.Repositories.FoyerRepository;
import org.example.foyertp.Repositories.UniversityRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class FoyerServiceImpl implements IFoyer {

    private final FoyerRepository foyerRepo;
    private final UniversityRepository universiteRepo;
    private final BlocRepository blocRepo;

    @Override
    public List<Foyer> retrieveAllFoyers() {
        return foyerRepo.findAll();
    }

    @Override
    public Foyer addFoyer(Foyer f) {
        return foyerRepo.save(f);
    }

    @Override
    public Foyer updateFoyer(Foyer f) {
        return foyerRepo.save(f);
    }

    @Override
    public Foyer retrieveFoyer(long idFoyer) {
        return foyerRepo.findById(idFoyer).orElseThrow(
                () -> new RuntimeException("Foyer non trouvé avec l'id: " + idFoyer)
        );
    }

    @Override
    public void removeFoyer(long idFoyer) {
        foyerRepo.deleteById(idFoyer);
    }

    @Override  // ✅ @Override ajouté car méthode maintenant dans l'interface
    public Optional<Foyer> getFoyerByNom(String nom) {
        log.info("Recherche du foyer avec le nom: {}", nom);
        return foyerRepo.findByNomFoyer(nom);
    }

    @Override
    public List<Foyer> getFoyersByNomAndCapacite(String nom, Long capaciteMax) {
        log.info("Recherche des foyers avec nom: {} et capacité < {}", nom, capaciteMax);
        return foyerRepo.findByNomFoyerAndCapaciteFoyerLessThan(nom, capaciteMax);
    }
}