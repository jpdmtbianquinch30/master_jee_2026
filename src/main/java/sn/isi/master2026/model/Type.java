package sn.isi.master2026.model;


import jakarta.persistence.*;
import lombok.*;


@Entity                            // Hibernate crée la table "type" en base
@Data                              // Lombok génère getters, setters, toString
@NoArgsConstructor                 // Constructeur vide requis par JPA
@AllArgsConstructor                // Constructeur avec tous les champs
public class Type {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // AUTO_INCREMENT
    @Column(name = "id", nullable = false)
    private int id;

    @Column
    @NonNull
    private String libelle;
}
