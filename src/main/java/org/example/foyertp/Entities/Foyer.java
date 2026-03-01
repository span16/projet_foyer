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
public class Foyer {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    Long idFoyer;
    String nomFoyer;
    Long capaciteFoyer;
    @OneToOne(mappedBy = "foyer")
    private Universite universite;
    @OneToMany(mappedBy = "foyer")
    Set<Bloc> blocs;


}
