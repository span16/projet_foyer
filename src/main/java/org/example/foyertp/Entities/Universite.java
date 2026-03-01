package org.example.foyertp.Entities;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
public class Universite {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    long idUniversite;
    String nomUniversite;
    String adresse ;
    @OneToOne

    private  Foyer foyer;


}
