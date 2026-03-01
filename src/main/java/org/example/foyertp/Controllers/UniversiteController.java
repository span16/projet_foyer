package org.example.foyertp.Controllers;


import lombok.RequiredArgsConstructor;
import org.example.foyertp.Entities.Universite;
import org.example.foyertp.Services.IUniversite;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/universite")
public class UniversiteController
{
    private final IUniversite iUniversite;

    @GetMapping("/getAll")
    public List<Universite> getAllUniversites() {
        return iUniversite.retrieveAllUniversities();
    }

    @PostMapping("/addUniversite")
    public Universite ajouterUniversite(@RequestBody Universite universite) {
        return iUniversite.addUniversite(universite);
    }

    @PutMapping("/updateUniversite")
    public Universite updateUniversite(@RequestBody Universite universite) {
        return iUniversite.updateUniversite(universite);
    }

    @GetMapping("/getUniversite/{idUniversite}")
    public Universite getUniversiteById(@PathVariable long idUniversite) {
        return iUniversite.retrieveUniversite(idUniversite);
    }


}
