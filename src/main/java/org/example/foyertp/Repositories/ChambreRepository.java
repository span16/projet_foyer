package org.example.foyertp.Repositories;

import org.example.foyertp.Entities.Chambre;
import org.example.foyertp.Entities.TypeChambre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre, Long>
{
    List<Chambre> findAllByNumeroChambreAndType(long numero, TypeChambre type);
    long countByBloc_IdBloc(Long idBloc);

}
