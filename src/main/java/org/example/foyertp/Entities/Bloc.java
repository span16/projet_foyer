package org.example.foyertp.Entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
public class Bloc {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    Long idBloc;
    String nomBloc;
    long capacityBloc ;
    @ManyToOne
    Foyer foyer;
    @OneToMany(mappedBy = "bloc")
    Set<Chambre> chambres ;

}
