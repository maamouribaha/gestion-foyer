package tn.esprit.workshopfoyer.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

import static jakarta.persistence.EnumType.STRING;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Chambre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idChambre;
    private long numChambre;
    @Enumerated(STRING)
    private TypeChambre typeChambre;

    @ManyToOne
    Bloc bloc;

    @OneToMany (mappedBy = "chambre", cascade = CascadeType.ALL)
    List<Reservation> reservations;

}
