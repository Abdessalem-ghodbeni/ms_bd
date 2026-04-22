package com.abdessalem.contratassurance.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Contrat implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numeroContrat;

    private LocalDate dateCreation;
    private LocalDate dateDebut;
    private LocalDate dateFin;

    @Enumerated(EnumType.STRING)
    private StatutContrat statut;

    // relations vers user-service
    private Long clientId;
    private Long agentId;

    // relation bidirectionnelle
    @OneToOne
    @JoinColumn(name = "demande_id")
    private DemandeContrat demande;
}
