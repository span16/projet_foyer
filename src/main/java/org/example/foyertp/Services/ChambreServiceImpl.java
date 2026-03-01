package org.example.foyertp.Services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.foyertp.Entities.Chambre;
import org.example.foyertp.Entities.TypeChambre;
import org.example.foyertp.Repositories.ChambreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor

public class ChambreServiceImpl implements IChambreService {
    private final ChambreRepository chambreRepo;


   @Override
    public List<Chambre> retrieveAllChambres(){
        return  chambreRepo.findAll();
    } ;

    @Override
    public Chambre addChambre(Chambre c){
        return chambreRepo.save(c);
    }

    @Override
    public Chambre updateChambre(Chambre c) {
        return chambreRepo.save(c);
    }

    @Override
    public Chambre retrieveChambre(long ChambreId) {
    return chambreRepo.findById(ChambreId).orElseThrow();
    }

    public void removeChambre(Long chambreId){
        chambreRepo.deleteById(chambreId);
    }



    public List<Chambre> recupererChambreparNumeroAndType(long num, TypeChambre typeChambre) {
        return chambreRepo.findAllByNumeroChambreAndType(num, typeChambre);
    }
    @Override
    public long compterChambresParBloc(Long idBloc) {
        log.info("Comptage des chambres pour le bloc id: {}", idBloc);
        return chambreRepo.countByBloc_IdBloc(idBloc);
    }


}
