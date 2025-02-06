package tn.esprit.workshopfoyer.Entity;

import jakarta.persistence.*;
import lombok.*;

import javax.xml.crypto.Data;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Reservation {
    @Id
    private String idReservation;

    private Date anneeUniversitaire;

    private boolean estValide;

    @ManyToOne
    Chambre chambre;

    @ManyToMany
    List<Etudiant> etudiants = new ArrayList<Etudiant>();

}
