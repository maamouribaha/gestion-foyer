package tn.esprit.workshopfoyer.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.workshopfoyer.Entity.Bloc;
import tn.esprit.workshopfoyer.Entity.Foyer;

import java.util.List;

@Repository
public interface FoyerRepository extends JpaRepository<Foyer, Long> {

}
