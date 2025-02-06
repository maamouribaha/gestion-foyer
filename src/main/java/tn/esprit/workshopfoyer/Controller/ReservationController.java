package tn.esprit.workshopfoyer.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import tn.esprit.workshopfoyer.Entity.Reservation;
import tn.esprit.workshopfoyer.Service.IReservationService;
import tn.esprit.workshopfoyer.Service.ReservationService;

import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/reservation")
public class ReservationController {
    @Autowired
    IReservationService reservationService;

    @GetMapping("/read")
    @ResponseBody
    public List<Reservation> getAllReservations() {
        return reservationService.retrieveAllReservation();
    }
    @PutMapping("/update")
    @ResponseBody
    public Reservation updateReservation(@RequestBody Reservation reservation) {
        return reservationService.updateReservation(reservation);
    }
    @GetMapping("/get/{id}")
    @ResponseBody
    public Reservation getReservationById(@PathVariable("id") String id ) {
        return reservationService.retrieveReservation(id);
    }

    @PostMapping("/add")
    public ResponseEntity<Reservation> ajouterReservation(
            @RequestParam long idChambre,
            @RequestParam long cinEtudiant) {

        Reservation reservation = reservationService.ajouterReservation(idChambre, cinEtudiant);
        return ResponseEntity.ok(reservation);
    }

    @PutMapping("/cancel")
    public ResponseEntity<Reservation> annulerReservation(@RequestParam long cinEtudiant) {
        Reservation reservation = reservationService.annulerReservation(cinEtudiant);
        return ResponseEntity.ok(reservation);
    }

    @GetMapping("/by-year-and-university")
    public ResponseEntity<List<Reservation>> getReservationsByYearAndUniversity(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date anneeUniversite,
            @RequestParam String nomUniversite) {

        List<Reservation> reservations = reservationService.getReservationParAnneeUniversitaireEtNomUniversite(anneeUniversite, nomUniversite);
        return ResponseEntity.ok(reservations);
    }
}
