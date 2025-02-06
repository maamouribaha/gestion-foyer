package tn.esprit.workshopfoyer.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import tn.esprit.workshopfoyer.Entity.Universite;
import tn.esprit.workshopfoyer.Service.IUniversiteService;
import tn.esprit.workshopfoyer.Service.UniversiteService;

import java.util.List;

@Controller
@RequestMapping("/universite")
public class UniversiteController{
    @Autowired
    IUniversiteService universiteService;

    @PostMapping("/create")
    @ResponseBody
    public Universite createUniversite(@RequestBody Universite universite){
        return universiteService.addUniversite(universite);

    }
    @GetMapping("/read")
    @ResponseBody
    public List<Universite> getAllUniversites(){
        return universiteService.retrieveAllUniversities();

    }
    @PutMapping("/update")
    @ResponseBody
    public Universite updateUniversite(@RequestBody Universite universite){
        return universiteService.updateUniversite(universite);
    }

    @GetMapping("/find/{id}")
    @ResponseBody
    public Universite getUniversityById(@PathVariable("id") Long id ){
        return universiteService.retrieveUniversite(id);
    }

    @PutMapping("/affecter/{id}")
    @ResponseBody
    public Universite affecterFoyerAUniversite(@PathVariable("id") long id,@RequestParam("nomUniversite") String nomUniversite){
        return universiteService.affecterFoyerAUniversite(id,nomUniversite);
    }

    @PutMapping("/desaffecterFoyer/{id}")
    public Universite desaffecterFoyerAUniversite(@PathVariable("id") long id) {
        return universiteService.desaffecterFoyerAUniversite(id);
    }
}
