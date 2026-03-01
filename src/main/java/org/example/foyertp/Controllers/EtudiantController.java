package org.example.foyertp.Controllers;

import lombok.RequiredArgsConstructor;
import org.example.foyertp.Entities.Etudiant;
import org.example.foyertp.Services.IEtudiant;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/etudiant")
public class EtudiantController {
    private final IEtudiant iEtudiant;

    @GetMapping("/getAll")
    public List<Etudiant> getAllEtudiants() {
        return iEtudiant.retrieveAllEtudiants();
    }

    @PostMapping("/addEtudiants")
    public List<Etudiant> ajouterEtudiants(@RequestBody List<Etudiant> etudiants) {
        return iEtudiant.addEtudiants(etudiants);
    }

    @DeleteMapping("/deleteEtudiant/{idEtudiant}")
    public void supprimerEtudiant(@PathVariable long idEtudiant) {
        iEtudiant.removeEtudiant(idEtudiant);
    }

    @PutMapping("/updateEtudiant")
    public Etudiant updateEtudiant(@RequestBody Etudiant etudiant) {
        return iEtudiant.updateEtudiant(etudiant);
    }

    @GetMapping("/getEtudiant/{idEtudiant}")
    public Etudiant getEtudiantById(@PathVariable long idEtudiant) {
        return iEtudiant.retrieveEtudiant(idEtudiant);
    }
    @GetMapping("/compter/{dateNaissance}/{ecole}")
    public long compterEtudiants(
            @PathVariable String dateNaissance,
            @PathVariable String ecole) {
        return iEtudiant.compterEtudiantsParDateEtEcole(LocalDate.parse(dateNaissance), ecole);
    }
}
