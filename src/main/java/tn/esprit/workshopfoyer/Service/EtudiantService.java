package tn.esprit.workshopfoyer.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.workshopfoyer.Entity.Etudiant;
import tn.esprit.workshopfoyer.Repository.EtudiantRepository;

import java.util.List;

@Service
public class EtudiantService implements IEtudiantService {
    @Autowired
    public EtudiantRepository etudiantRepository;

    @Override
    public Etudiant addEtudiants(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }
    @Override
    public List<Etudiant> retrieveAllEtudiants() {
        return etudiantRepository.findAll();
    }
    @Override
    public Etudiant updateEtudiant(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }
    @Override
    public void removeEtudiant(long idEtudiant){
        etudiantRepository.deleteById(idEtudiant);
    }
    @Override
    public Etudiant retrieveEtudiant(long idEtudiant){
        return etudiantRepository.findById(idEtudiant).get();
    }

}
