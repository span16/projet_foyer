package org.example.foyertp.Services;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.foyertp.Entities.Foyer;
import org.example.foyertp.Entities.Universite;
import org.example.foyertp.Repositories.FoyerRepository;
import org.example.foyertp.Repositories.UniversityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class UniversiteServiceImpl implements IUniversite{
    private final UniversityRepository universiteRepo;
    private final FoyerRepository foyerRepo;

    @Override
    public List<Universite> retrieveAllUniversities() {
        return universiteRepo.findAll();
    }

    @Override
    public Universite addUniversite(Universite u) {
        return universiteRepo.save(u);
    }

    @Override
    public Universite updateUniversite(Universite u) {
        return universiteRepo.save(u);
    }

    @Override
    public Universite retrieveUniversite(long idUniversite) {
        return universiteRepo.findById(idUniversite).orElseThrow();
    }



}
