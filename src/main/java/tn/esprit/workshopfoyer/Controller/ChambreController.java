package tn.esprit.workshopfoyer.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import tn.esprit.workshopfoyer.Entity.Chambre;
import tn.esprit.workshopfoyer.Entity.TypeChambre;
import tn.esprit.workshopfoyer.Service.IChambreService;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/chambre")
public class ChambreController {
    @Autowired
    private IChambreService chambreService;

    @PutMapping ("/create")
    @ResponseBody
    public Chambre addChambre(@RequestBody Chambre chambre) {
        return chambreService.addChambre(chambre);
    }

    @GetMapping("/read")
    public List<Chambre> getChambre() {
        return chambreService.retrieveAllChambres();
    }
    @PutMapping("/update")
    @ResponseBody
    public Chambre updateChambre(@RequestBody Chambre chambre) {
        return chambreService.updateChambre(chambre);
    }
    @GetMapping("/find/{id}")
    @ResponseBody
    public Chambre getChambreById(@PathVariable("id") Long id ) {
        return chambreService.retrieveChambre(id);
    }
    @GetMapping("/bloc/{id}/type")
    public ResponseEntity<List<Chambre>> getChambresParBlocEtType(
            @PathVariable("id") long id,
            @RequestParam TypeChambre typeC) {

        List<Chambre> chambres = chambreService.getChambresParBlocEtType(id, typeC);
        return ResponseEntity.ok(chambres);
    }
    @GetMapping("/universite")
    public ResponseEntity<List<Chambre>> getChambresParNomUniversite(
            @RequestParam String nomUniversite) {

        List<Chambre> chambres = chambreService.getChambresParNomUniversite(nomUniversite);
        return ResponseEntity.ok(chambres);
    }

    @Scheduled(cron = "0 0 0 * * ?") // Runs daily at midnight
    public void checkUnreservedRooms() {
        Date currentYear = getCurrentAcademicYear();
        List<Chambre> unreservedRooms = chambreService.getChambresNonReserveesPendantAnnee(currentYear);

        System.out.println("Unreserved Rooms for Academic Year " + currentYear + ":");
        unreservedRooms.forEach(room -> System.out.println("Room ID: " + room.getIdChambre() + ", Type: " + room.getTypeChambre()));
    }

    private Date getCurrentAcademicYear() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.DAY_OF_YEAR, 1);
        return calendar.getTime();
    }

    @GetMapping("/chambres/unreserved")
    public List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(
            @RequestParam String nomUniversite,
            @RequestParam TypeChambre typeChambre) {
        return chambreService.getChambresNonReserveParNomUniversiteEtTypeChambre(nomUniversite, typeChambre);
    }

}



