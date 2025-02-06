package tn.esprit.workshopfoyer.Service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.workshopfoyer.Entity.Bloc;
import tn.esprit.workshopfoyer.Entity.Foyer;
import tn.esprit.workshopfoyer.Entity.Universite;
import tn.esprit.workshopfoyer.Repository.BlocRepository;
import tn.esprit.workshopfoyer.Repository.FoyerRepository;
import tn.esprit.workshopfoyer.Repository.UniversiteRepository;

import java.util.List;
@Service
public class FoyerService implements IFoyerService {
    @Autowired
    private FoyerRepository foyerRepository;

    @Autowired
    private BlocRepository blocRepository;

    @Autowired
    private UniversiteRepository universiteRepository;

    @Override
    public Foyer addFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }
    @Override
    public List<Foyer> retrieveAllFoyers() {
        return foyerRepository.findAll();
    }
    @Override
    public Foyer updateFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }

    public Foyer retrieveFoyer (long idFoyer){
        return foyerRepository.findById(idFoyer).get();
    }

    @Override
    public void removeFoyer(long idFoyer) {
        foyerRepository.deleteById(idFoyer);
    }

    @Override
    public Foyer ajouterFoyerEtAffecterAUniversite(Foyer foyer, long idUniversite) {
        Universite universite = universiteRepository.findById(idUniversite)
                .orElseThrow(() -> new EntityNotFoundException("Universite not found"));

        foyer.setUniversite(universite);

        Foyer savedFoyer = foyerRepository.save(foyer);

        universite.setFoyer(savedFoyer);
        universiteRepository.save(universite);

        return savedFoyer;
    }

}
