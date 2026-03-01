package org.example.foyertp.Services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.foyertp.Entities.Etudiant;
import org.example.foyertp.Repositories.EtudiantRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class EtudiantServiceImpl implements IEtudiant {
    private final EtudiantRepository etudiantRepo;

    @Override
    public List<Etudiant> retrieveAllEtudiants() {
        return etudiantRepo.findAll();
    }

    @Override
    public List<Etudiant> addEtudiants(List<Etudiant> etudiants) {
        return etudiantRepo.saveAll(etudiants);
    }

    @Override
    public Etudiant updateEtudiant(Etudiant e) {
        return etudiantRepo.save(e);
    }

    @Override
    public Etudiant retrieveEtudiant(long idEtudiant) {
        return etudiantRepo.findById(idEtudiant).orElseThrow();
    }

    @Override
    public void removeEtudiant(long idEtudiant) {
        etudiantRepo.deleteById(idEtudiant);
    }
    @Override
    public long compterEtudiantsParDateEtEcole(LocalDate dateNaissance, String ecole) {
        log.info("Comptage des étudiants nés après {} et de l'école: {}", dateNaissance, ecole);
        return etudiantRepo.countByDateNaissanceAfterAndEcole(dateNaissance, ecole);
    }
}
