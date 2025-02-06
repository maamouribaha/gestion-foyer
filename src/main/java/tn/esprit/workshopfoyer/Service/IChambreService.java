package tn.esprit.workshopfoyer.Service;

import tn.esprit.workshopfoyer.Entity.Chambre;
import tn.esprit.workshopfoyer.Entity.TypeChambre;

import java.util.Date;
import java.util.List;

public interface IChambreService {
    List<Chambre> retrieveAllChambres();
    Chambre addChambre(Chambre c);
    Chambre updateChambre (Chambre c);
    Chambre retrieveChambre (long idChambre);
    List<Chambre> getChambresParBlocEtType(long idBloc, TypeChambre typeC);
    List<Chambre> getChambresParBlocEtType2(long idBloc, TypeChambre typeC);
    List<Chambre> getChambresParNomUniversite(String nomUniversite);
    List<Chambre> getChambresNonReserveesPendantAnnee(Date anneeUniversitaire);
    List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(String nomUniversite, TypeChambre typeChambre);

}
