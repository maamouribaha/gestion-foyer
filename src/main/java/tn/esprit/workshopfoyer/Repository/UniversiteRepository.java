package tn.esprit.workshopfoyer.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.workshopfoyer.Entity.Universite;
@Repository
public interface UniversiteRepository extends JpaRepository<Universite,Long> {
    public Universite findByNomUniversite(String name);

}
