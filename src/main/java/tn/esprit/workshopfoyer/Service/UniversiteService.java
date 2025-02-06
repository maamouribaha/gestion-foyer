package tn.esprit.workshopfoyer.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.workshopfoyer.Entity.Foyer;
import tn.esprit.workshopfoyer.Entity.Universite;
import tn.esprit.workshopfoyer.Repository.FoyerRepository;
import tn.esprit.workshopfoyer.Repository.UniversiteRepository;

import java.util.List;
import java.util.Optional;

@Service
public class UniversiteService implements IUniversiteService {
    @Autowired
    UniversiteRepository universiteRepository;

    @Autowired
    FoyerRepository foyerRepository;

    @Override
    public Universite addUniversite(Universite universite) {
        return universiteRepository.save(universite);
    }
    @Override
    public List<Universite> retrieveAllUniversities() {
        return universiteRepository.findAll();
    }
    @Override
    public Universite updateUniversite(Universite universite) {
        return universiteRepository.save(universite);
    }
    public Universite retrieveUniversite(long id) {
        return universiteRepository.findById(id).get();
    }

    @Override
    public Universite affecterFoyerAUniversite(long idFoyer, String nomUniversite) {
        Universite universite = universiteRepository.findByNomUniversite(nomUniversite);
        Foyer foyer = foyerRepository.findById(idFoyer).get();
        universite.setFoyer(foyer);
        universiteRepository.save(universite);
        return universite;
    }

    @Override
    public Universite desaffecterFoyerAUniversite(long idUniversite) {
        Universite universite = universiteRepository.findById(idUniversite)
                .orElseThrow(() -> new RuntimeException("Université not found"));

        if (universite.getFoyer() != null) {
            Foyer foyer = universite.getFoyer();
            universite.setFoyer(null);
            universiteRepository.save(universite);
            foyer.setUniversite(null);
            foyerRepository.save(foyer);
        }

        return universite;
    }


}
