package tn.esprit.workshopfoyer.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.workshopfoyer.Entity.Chambre;
import tn.esprit.workshopfoyer.Entity.TypeChambre;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre, Long> {

    @Query("SELECT c FROM Chambre c WHERE c.bloc.id = :idBloc AND c.typeChambre = :typeC")
    List<Chambre> findChambresByBlocIdAndType(@Param("idBloc") long idBloc, @Param("typeC") TypeChambre typeC);

    List<Chambre> findByBlocIdAndTypeChambre(long idBloc, TypeChambre typeC);

    @Query("SELECT c FROM Chambre c WHERE c.bloc.foyer.universite.nomUniversite = :nomUniversite")
    List<Chambre> findChambresByUniversiteName(@Param("nomUniversite") String nomUniversite);

    Optional<Chambre> findById(long id);

    @Query("SELECT c FROM Chambre c WHERE c.idChambre NOT IN " +
            "(SELECT r.chambre.idChambre FROM Reservation r WHERE r.anneeUniversitaire = :anneeUniversitaire)")
    List<Chambre> findUnreservedChambresByAnneeUniversitaire(@Param("anneeUniversitaire") Date anneeUniversitaire);

    @Query("SELECT c FROM Chambre c " +
            "WHERE c.typeChambre = :typeChambre " +
            "AND c.bloc.foyer.universite.nomUniversite = :nomUniversite " +
            "AND c.idChambre NOT IN (" +
            "   SELECT r.chambre.idChambre FROM Reservation r " +
            "   WHERE r.anneeUniversitaire = :currentYear " +
            ")")
    List<Chambre> findUnreservedChambresByUniversiteAndTypeChambre(
            @Param("nomUniversite") String nomUniversite,
            @Param("typeChambre") TypeChambre typeChambre,
            @Param("currentYear") Date currentYear);
}
