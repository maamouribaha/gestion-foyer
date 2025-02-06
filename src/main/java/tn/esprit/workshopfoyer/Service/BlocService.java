package tn.esprit.workshopfoyer.Service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.workshopfoyer.Entity.Bloc;
import tn.esprit.workshopfoyer.Entity.Chambre;
import tn.esprit.workshopfoyer.Repository.BlocRepository;
import tn.esprit.workshopfoyer.Repository.ChambreRepository;

import java.util.List;
@Service
public class BlocService implements IBlocService {
    @Autowired
    private BlocRepository blocRepository;
    @Autowired
    private ChambreRepository chambreRepository;

    @Override
    public Bloc addBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }
    @Override
    public List<Bloc> retrieveBlocs() {
        return blocRepository.findAll();
    }
    @Override
    public Bloc updateBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }
    @Override
    public void removeBloc(long idBloc){
        blocRepository.deleteById(idBloc);
    }
    @Override
    public Bloc retrieveBloc (long idBloc){
        return blocRepository.findById(idBloc).get();
    }

    @Override
    public Bloc affecterChambresABloc(List<Long> numChambre, long idBloc) {
        Bloc bloc = blocRepository.findById(idBloc).orElse(null);
        List<Chambre> chambres = chambreRepository.findAllById(numChambre);

        for (Chambre chambre : chambres) {
            chambre.setBloc(bloc);
        }
        chambreRepository.saveAll(chambres);

        return bloc;
    }

    }

