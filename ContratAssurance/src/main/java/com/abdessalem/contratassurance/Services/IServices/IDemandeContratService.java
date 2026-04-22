package com.abdessalem.contratassurance.Services.IServices;

import com.abdessalem.contratassurance.Entity.DemandeContrat;
import com.abdessalem.contratassurance.Entity.StatutDemande;

import java.util.List;

public interface IDemandeContratService {
    DemandeContrat ajouterDemande(DemandeContrat demande);

    List<DemandeContrat> getAllDemandes();
    DemandeContrat changerStatut(Long id, StatutDemande nouveauStatut);
}
