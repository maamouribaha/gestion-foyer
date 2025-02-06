package tn.esprit.workshopfoyer.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.workshopfoyer.Entity.Bloc;
@Repository
public interface BlocRepository extends JpaRepository<Bloc, Long> {

}
