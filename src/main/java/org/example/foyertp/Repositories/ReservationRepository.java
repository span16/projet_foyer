package org.example.foyertp.Repositories;

import org.example.foyertp.Entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByAnneeUniversaireAndEstValide(LocalDate anneeUniversaire, boolean estValide);

}
