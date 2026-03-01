package org.example.foyertp.Controllers;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.foyertp.Entities.Chambre;
import org.example.foyertp.Entities.TypeChambre;
import org.example.foyertp.Services.IChambreService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Tag(name="Gestion Chambre")
@RequestMapping("/api/chambre")
public class ChambreController {
    private final IChambreService iChambreService;

    @GetMapping("/getAll")
    public List<Chambre> getAllChambres() {
        return iChambreService.retrieveAllChambres();
    }
    @PostMapping("/addChambre")
    public Chambre ajouterChambre(@RequestBody Chambre chambre) {
        return iChambreService.addChambre(chambre);
    }
    @Operation(description = "recuperer toutes les chambres de la base de données")
    @DeleteMapping("/deleteChambre/{idChambre}")
    public void supprimerChambre(@PathVariable long idChambre) {
        iChambreService.removeChambre(idChambre);
    }
    @PutMapping("/updateChambre")
    @Operation(description = "modifier la chambre")
    public Chambre updateChambre(@RequestBody Chambre chambre) {
        return iChambreService.updateChambre(chambre);
    }
    @GetMapping("/getchambre/{idChambre}")
    public Chambre getChambreById(@PathVariable long idChambre) {
        return iChambreService.retrieveChambre(idChambre);

    }

    @Operation (description= "recuperer chambre par numero et type")
    @GetMapping("/getByNumAndType/{numeroChambre}/{type}")
    public List<Chambre> getChambreByNumAndType(@PathVariable  long numeroChambre, @PathVariable  TypeChambre type) {
        return iChambreService.recupererChambreparNumeroAndType(numeroChambre, type);
    }

    @Operation(description = "Compter le nombre de chambres d'un bloc donné")
    @GetMapping("/compterParBloc/{idBloc}")
    public long compterChambresParBloc(@PathVariable Long idBloc) {
        return iChambreService.compterChambresParBloc(idBloc);
    }

}