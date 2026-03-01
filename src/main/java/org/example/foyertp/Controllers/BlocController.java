package org.example.foyertp.Controllers;


import lombok.RequiredArgsConstructor;
import org.example.foyertp.Entities.Bloc;
import org.example.foyertp.Services.IBlocService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/bloc")
public class BlocController {
    private final IBlocService iBlocService;

    @GetMapping("/getAll")
    public List<Bloc> getAllBlocs() {
        return iBlocService.retrieveBlocs();
    }

    @PostMapping("/addBloc")
    public Bloc ajouterBloc(@RequestBody Bloc bloc) {
        return iBlocService.addBloc(bloc);
    }

    @DeleteMapping("/deleteBloc/{idBloc}")
    public void supprimerBloc(@PathVariable long idBloc) {
        iBlocService.removeBloc(idBloc);
    }

    @PutMapping("/updateBloc")
    public Bloc updateBloc(@RequestBody Bloc bloc) {
        return iBlocService.updateBloc(bloc);
    }

    @GetMapping("/getBloc/{idBloc}")
    public Bloc getBlocById(@PathVariable long idBloc) {
        return iBlocService.retrieveBloc(idBloc);
    }


}
