package org.example.foyertp.Services;

import org.example.foyertp.Entities.Reservation;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

public interface IReservationService {
    //  List<Reservation> retrieveAllReservation();
    //  Reservation updateReservation (Reservation res);
    // Reservation retrieveReservation (String idReservation);

    //  List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(Date anneeUniversite, String nomUniversite);
    List<Reservation> retrieveAllReservation();

    Reservation updateReservation(Reservation res);

    Reservation retrieveReservation(Long idReservation);
    List<Reservation> getReservationsValidesParAnnee(LocalDate anneeUniversaire);

}