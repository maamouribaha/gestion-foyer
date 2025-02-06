package tn.esprit.workshopfoyer.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import tn.esprit.workshopfoyer.Entity.Etudiant;
import tn.esprit.workshopfoyer.Service.IEtudiantService;

import java.util.List;

@Controller
@RequestMapping("/etudiant")
public class EtudiantController {
    @Autowired
    private IEtudiantService etudiantService;

    @PutMapping
    @ResponseBody
    public Etudiant addEtudiant(@RequestBody Etudiant etudiant) {
        return etudiantService.addEtudiants(etudiant);
    }
    @GetMapping("/read")
    @ResponseBody
    public List<Etudiant> getAllEtudiants() {
        return etudiantService.retrieveAllEtudiants();
    }
    @PutMapping("/update")
    @ResponseBody
    public Etudiant updateEtudiant(@RequestBody Etudiant etudiant) {
        return etudiantService.updateEtudiant(etudiant);
    }
    @DeleteMapping("/delete")
    @ResponseBody
    public void deleteEtudiant(@RequestParam Long id) {
        etudiantService.removeEtudiant(id);
    }
    @GetMapping("/get/{id}")
    @ResponseBody
    public Etudiant getEtudiantById(@PathVariable("id") Long id) {
        return etudiantService.retrieveEtudiant(id);
    }


}
