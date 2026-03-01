package org.example.foyertp.Services;

import org.example.foyertp.Entities.Chambre;
import org.example.foyertp.Entities.TypeChambre;

import java.util.List;

public interface IChambreService {
    List<Chambre> retrieveAllChambres();
    Chambre addChambre(Chambre c);
    Chambre updateChambre(Chambre c);
    Chambre retrieveChambre(long idChambre);
    void removeChambre(Long chambreId);

  List<Chambre> recupererChambreparNumeroAndType(long num , TypeChambre typeChambre);
    long compterChambresParBloc(Long idBloc);

}
