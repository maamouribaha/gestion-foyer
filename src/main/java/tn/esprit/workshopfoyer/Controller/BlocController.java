package tn.esprit.workshopfoyer.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import tn.esprit.workshopfoyer.Entity.Bloc;
import tn.esprit.workshopfoyer.Service.IBlocService;

import java.util.List;

@Controller
@RequestMapping("/bloc")
public class BlocController {
    @Autowired
    private IBlocService blocService;

    @PostMapping("/create")
    @ResponseBody
    public Bloc addBloc(@RequestBody Bloc bloc) {
        return blocService.addBloc(bloc);
    }
    @GetMapping("/read")
    @ResponseBody
    public List<Bloc> getAllBlocs() {
        return blocService.retrieveBlocs();
    }

    @PutMapping("/update")
    @ResponseBody
    public Bloc updateBloc(@RequestBody Bloc bloc) {
        return blocService.updateBloc(bloc);
    }
    @DeleteMapping("/delete/{id}")
    @ResponseBody
    public void deleteBloc(@PathVariable long id) {
        blocService.removeBloc(id);
    }
    @GetMapping("/get/{id}")
    @ResponseBody
    public Bloc getBlocById(@PathVariable("id") long id) {
        return blocService.retrieveBloc(id);
    }

    @PutMapping("/{id}/chambres")
    public ResponseEntity<Bloc> affecterChambresABloc(
            @RequestBody List<Long> numChambre,
            @PathVariable("id") long id) {

        Bloc updatedBloc = blocService.affecterChambresABloc(numChambre, id);
        return ResponseEntity.ok(updatedBloc);
    }
}

