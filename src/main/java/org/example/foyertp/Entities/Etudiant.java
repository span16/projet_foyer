package org.example.foyertp.Entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
public class Etudiant {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    Long idEtudiant;
    String nomEt ;
    String prenomEt ;
    long cin;
    String ecole ;
    LocalDate dateNaissance ;
    @ManyToMany(mappedBy = "etudiants")
    Set<Reservation> reservations ;


}
