package tn.esprit.workshopfoyer.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Foyer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idFoyer;
    private String nomFoyer;
    private long CapaciteFoyer;

    @OneToOne
    Universite universite;

    @OneToMany (mappedBy = "foyer", cascade = CascadeType.ALL)
    List<Bloc> blocs = new ArrayList<Bloc>();
}
