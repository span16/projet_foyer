package org.example.foyertp.Controllers;

import lombok.RequiredArgsConstructor;
import org.example.foyertp.Entities.Reservation;
import org.example.foyertp.Services.IReservationService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/reservation")
public class ReservationController {
    private final IReservationService iReservationService;

    @GetMapping("/getAll")
    public List<Reservation> getAllReservations() {
        return iReservationService.retrieveAllReservation();
    }

    @PutMapping("/updateReservation")
    public Reservation updateReservation(@RequestBody Reservation reservation) {
        return iReservationService.updateReservation(reservation);
    }

    @GetMapping("/getReservation/{idReservation}")
    public Reservation getReservationById(@PathVariable Long idReservation) {
        return iReservationService.retrieveReservation(idReservation);
    }
    @GetMapping("/valides/{annee}")
    public List<Reservation> getReservationsValides(@PathVariable String annee) {
        LocalDate anneeUniversaire = LocalDate.parse(annee);
        return iReservationService.getReservationsValidesParAnnee(anneeUniversaire);
    }
}
