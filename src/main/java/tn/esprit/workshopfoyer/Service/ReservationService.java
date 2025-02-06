package tn.esprit.workshopfoyer.Service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.workshopfoyer.Entity.Chambre;
import tn.esprit.workshopfoyer.Entity.Etudiant;
import tn.esprit.workshopfoyer.Entity.Reservation;
import tn.esprit.workshopfoyer.Entity.Universite;
import tn.esprit.workshopfoyer.Repository.ChambreRepository;
import tn.esprit.workshopfoyer.Repository.EtudiantRepository;
import tn.esprit.workshopfoyer.Repository.ReservationRepository;
import tn.esprit.workshopfoyer.Repository.UniversiteRepository;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
@Service
public class ReservationService implements IReservationService {
    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private EtudiantRepository etudiantRepository;

    @Autowired
    private ChambreRepository chambreRepository;

    @Autowired
    private UniversiteRepository universiteRepository;


    @Override
    public List<Reservation> retrieveAllReservation() {
        return reservationRepository.findAll();
    }
    @Override
    public Reservation updateReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }
    @Override
    public Reservation retrieveReservation(String id) {
        return reservationRepository.findById(id).orElse(null);
    }

    @Override
    public Reservation ajouterReservation(long idChambre, long cinEtudiant) {
        Chambre chambre = chambreRepository.findById(idChambre)
                .orElseThrow(() -> new EntityNotFoundException("Chambre not found with ID: " + idChambre));

        Etudiant etudiant = etudiantRepository.findByCin(cinEtudiant)
                .orElseThrow(() -> new EntityNotFoundException("Etudiant not found with CIN: " + cinEtudiant));

        String reservationId = generateReservationId(chambre);

        Reservation reservation = new Reservation();
        reservation.setIdReservation(reservationId);
        reservation.setAnneeUniversitaire(new Date());
        reservation.setEstValide(true);
        reservation.setChambre(chambre);
        reservation.getEtudiants().add(etudiant);
        etudiant.getReservations().add(reservation);

        return reservationRepository.save(reservation);
    }

    private String generateReservationId(Chambre chambre) {
        String numChambre = String.valueOf(chambre.getNumChambre());
        String nomBloc = chambre.getBloc().getNomBloc();
        String anneeUniversitaire = String.valueOf(new Date().getYear() + 1900); // Extract year
        return numChambre + "-" + nomBloc + "-" + anneeUniversitaire;
    }

    public Reservation annulerReservation(long cinEtudiant) {
        Etudiant etudiant = etudiantRepository.findByCin(cinEtudiant)
                .orElseThrow(() -> new EntityNotFoundException("Etudiant not found with CIN: " + cinEtudiant));

        Reservation reservation = etudiant.getReservations().stream()
                .filter(Reservation::isEstValide)
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("No active Reservation found for this student"));

        reservation.setEstValide(false);
        reservation.getEtudiants().remove(etudiant);
        etudiant.getReservations().remove(reservation);

        Chambre chambre = reservation.getChambre();
        if (chambre != null) {
            chambre.getReservations().remove(reservation);
            chambreRepository.save(chambre);
        }

        return reservationRepository.save(reservation);
    }

    @Override
    public List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(Date anneeUniversitaire, String nomUniversite) {
        Universite universite = universiteRepository.findByNomUniversite(nomUniversite);

        if (universite == null) {
            throw new EntityNotFoundException("University not found with name: " + nomUniversite);
        }

        return reservationRepository.findByAnneeUniversitaireAndUniversite(anneeUniversitaire, universite.getIdUniversite());
    }

}

