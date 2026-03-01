package org.example.foyertp.Services;

import org.example.foyertp.Entities.Universite;

import java.util.List;

public interface IUniversite {
    List<Universite> retrieveAllUniversities();
    Universite addUniversite (Universite u);
    Universite updateUniversite (Universite u);
    Universite retrieveUniversite (long idUniversite);

}
