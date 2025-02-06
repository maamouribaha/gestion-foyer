package tn.esprit.workshopfoyer.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import tn.esprit.workshopfoyer.Entity.Foyer;
import tn.esprit.workshopfoyer.Service.FoyerService;
import tn.esprit.workshopfoyer.Service.IFoyerService;

import java.util.List;

@Controller
@RequestMapping("/foyer")
public class FoyerController {
    @Autowired
    private IFoyerService foyerService;

    @PutMapping("/create")
    @ResponseBody
    public Foyer addFoyer(@RequestBody Foyer foyer) {
        return foyerService.addFoyer(foyer);
    }
    @GetMapping("/read")
    @ResponseBody
    public List<Foyer> getAllFoyers() {
        return foyerService.retrieveAllFoyers();
    }
    @PutMapping("/update")
    @ResponseBody
    public Foyer updateFoyer(@RequestBody Foyer foyer) {
        return foyerService.updateFoyer(foyer);
    }
    @DeleteMapping("/delete")
    @ResponseBody
    public void deleteFoyer(@RequestBody Long id ) {
        foyerService.removeFoyer(id);
    }
    @GetMapping("/find/{id}")
    @ResponseBody
    public Foyer getFoyerById(@PathVariable("id") Long id) {
        return foyerService.retrieveFoyer(id);
    }
    @PostMapping("/add/{id}")
    public ResponseEntity<Foyer> ajouterFoyerEtAffecterAUniversite(
            @RequestBody Foyer foyer,
            @PathVariable("id") long id) {

        Foyer savedFoyer = foyerService.ajouterFoyerEtAffecterAUniversite(foyer, id);
        return ResponseEntity.ok(savedFoyer);
    }
}
