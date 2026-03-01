package org.example.foyertp.Services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.foyertp.Entities.*;
import org.example.foyertp.Repositories.BlocRepository;
import org.example.foyertp.Repositories.ChambreRepository;
import org.example.foyertp.Repositories.EtudiantRepository;
import org.example.foyertp.Repositories.ReservationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.HashSet;
import java.util.List;

import static org.example.foyertp.Entities.TypeChambre.DOUBLE;

@Service
@Slf4j
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservationService {

    private final ReservationRepository reservationRepo;
    private final ChambreRepository chambreRepo;
    private final EtudiantRepository etudiantRepo;

    @Override
    public List<Reservation> retrieveAllReservation() {
        return reservationRepo.findAll();
    }

    @Override
    public Reservation updateReservation(Reservation res) {
        return reservationRepo.save(res);
    }

    @Override
    public Reservation retrieveReservation(Long idReservation) {
        return reservationRepo.findById(idReservation).orElseThrow();
    }

    @Override
    public List<Reservation> getReservationsValidesParAnnee(LocalDate anneeUniversaire) {
        log.info("Recherche des réservations valides pour l'année: {}", anneeUniversaire);
        return reservationRepo.findByAnneeUniversaireAndEstValide(anneeUniversaire, true);
    }


}




