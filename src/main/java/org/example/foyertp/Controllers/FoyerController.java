package org.example.foyertp.Controllers;


import lombok.RequiredArgsConstructor;
import org.example.foyertp.Entities.Foyer;
import org.example.foyertp.Services.IFoyer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/foyer")
public class FoyerController {
    private final IFoyer iFoyer;

    @GetMapping("/getAll")
    public List<Foyer> getAllFoyers() {
        return iFoyer.retrieveAllFoyers();
    }

    @PostMapping("/addFoyer")
    public Foyer ajouterFoyer(@RequestBody Foyer foyer) {
        return iFoyer.addFoyer(foyer);
    }

    @DeleteMapping("/deleteFoyer/{idFoyer}")
    public void supprimerFoyer(@PathVariable long idFoyer) {
        iFoyer.removeFoyer(idFoyer);
    }

    @PutMapping("/updateFoyer")
    public Foyer updateFoyer(@RequestBody Foyer foyer) {
        return iFoyer.updateFoyer(foyer);
    }

    @GetMapping("/getFoyer/{idFoyer}")
    public Foyer getFoyerById(@PathVariable long idFoyer) {
        return iFoyer.retrieveFoyer(idFoyer);
    }

    @GetMapping("/getByNom/{nom}")
    public ResponseEntity<Foyer> getFoyerByNom(@PathVariable String nom) {
        return iFoyer.getFoyerByNom(nom)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/getByNomAndCapacite/{nom}/{capacite}")
    public List<Foyer> getFoyersByNomAndCapacite(
            @PathVariable String nom,
            @PathVariable Long capacite) {
        return iFoyer.getFoyersByNomAndCapacite(nom, capacite);
    }
}
