package org.example.foyertp.Services;

import org.example.foyertp.Entities.Etudiant;

import java.util.List;
import java.time.LocalDate;
import java.util.List;

public interface IEtudiant {
    List<Etudiant> retrieveAllEtudiants();
    List<Etudiant> addEtudiants (List<Etudiant> etudiants);
    Etudiant updateEtudiant (Etudiant e);
    Etudiant retrieveEtudiant(long idEtudiant);
    void removeEtudiant(long idEtudiant);
    long compterEtudiantsParDateEtEcole(LocalDate dateNaissance, String ecole);

}
