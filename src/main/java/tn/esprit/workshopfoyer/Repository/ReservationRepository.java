package tn.esprit.workshopfoyer.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.workshopfoyer.Entity.Reservation;

import java.util.Date;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, String> {
    @Query("SELECT r FROM Reservation r WHERE r.anneeUniversitaire = :anneeUniversitaire AND r.chambre.bloc.foyer.universite.idUniversite = :idUniversite")
    List<Reservation> findByAnneeUniversitaireAndUniversite(@Param("anneeUniversitaire") Date anneeUniversitaire, @Param("idUniversite") long idUniversite);

}
