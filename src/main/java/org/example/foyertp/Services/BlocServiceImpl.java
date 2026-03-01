package org.example.foyertp.Services;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.foyertp.Entities.Bloc;
import org.example.foyertp.Entities.Chambre;
import org.example.foyertp.Repositories.BlocRepository;
import org.springframework.stereotype.Service;
import org.example.foyertp.Repositories.ChambreRepository;


import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class BlocServiceImpl implements IBlocService{
    private final BlocRepository blocRepo;
    private final ChambreRepository chambreRepo;

    @Override
    public List<Bloc> retrieveBlocs() {
        return blocRepo.findAll();
    }

    @Override
    public Bloc updateBloc(Bloc bloc) {
        return blocRepo.save(bloc);
    }

    @Override
    public Bloc addBloc(Bloc bloc) {
        return blocRepo.save(bloc);
    }

    @Override
    public Bloc retrieveBloc(long idBloc) {
        return blocRepo.findById(idBloc).orElseThrow();
    }

    @Override
    public void removeBloc(long idBloc) {
        blocRepo.deleteById(idBloc);
    }


}
