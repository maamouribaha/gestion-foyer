package tn.esprit.workshopfoyer.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.workshopfoyer.Entity.*;
import tn.esprit.workshopfoyer.Repository.BlocRepository;
import tn.esprit.workshopfoyer.Repository.ChambreRepository;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
public class ChambreService implements IChambreService {
    @Autowired
    private ChambreRepository chambreRepository;
    @Autowired
    private BlocRepository blocRepository;

    @Override
    public Chambre addChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }
    @Override
    public List<Chambre> retrieveAllChambres() {
        return chambreRepository.findAll();
    }
    @Override
    public Chambre updateChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public Chambre retrieveChambre(long id) {
        return chambreRepository.findById(id).orElse(null);
    }

    @Override
    public List<Chambre> getChambresParBlocEtType(long idBloc, TypeChambre typeC) {
        return chambreRepository.findChambresByBlocIdAndType(idBloc, typeC);
    }
    @Override
    public List<Chambre> getChambresParBlocEtType2(long idBloc, TypeChambre typeC) {
        return chambreRepository.findByBlocIdAndTypeChambre(idBloc, typeC);
    }

    @Override
    public List<Chambre> getChambresParNomUniversite(String nomUniversite) {
        return chambreRepository.findChambresByUniversiteName(nomUniversite);
    }

    @Override
    public List<Chambre> getChambresNonReserveesPendantAnnee(Date anneeUniversitaire) {
        return chambreRepository.findUnreservedChambresByAnneeUniversitaire(anneeUniversitaire);
    }

    @Override
    public List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(String nomUniversite, TypeChambre typeChambre) {
        Date currentAcademicYear = getCurrentAcademicYear();
        return chambreRepository.findUnreservedChambresByUniversiteAndTypeChambre(nomUniversite, typeChambre, currentAcademicYear);
    }

    private Date getCurrentAcademicYear() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.DAY_OF_YEAR, 1); // Set to the first day of the current year
        return calendar.getTime();
    }

}













