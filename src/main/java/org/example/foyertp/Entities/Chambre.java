package org.example.foyertp.Entities;


import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import javax.annotation.processing.Generated;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
public class Chambre {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
   Long idChambre;
    Long numeroChambre;
    @Enumerated(EnumType.STRING)
    TypeChambre type ;
    @ManyToOne
    Bloc bloc;
    @OneToMany
    Set<Reservation> reservations ;



}
