package com.abdessalem.contratassurance.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Data
public class DemandeContrat implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String typeCouverture;

    private LocalDate dateDemande;

    @Enumerated(EnumType.STRING)
    private StatutDemande statut;

    // relation avec user-service
    private Long clientId;

    // relation bidirectionnelle avec contrat
    @OneToOne(mappedBy = "demande", cascade = CascadeType.ALL)
    private Contrat contrat;

}
