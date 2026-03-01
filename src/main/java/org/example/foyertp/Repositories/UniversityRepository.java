package org.example.foyertp.Repositories;

import org.example.foyertp.Entities.Universite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UniversityRepository extends JpaRepository<Universite , Long> {
}
