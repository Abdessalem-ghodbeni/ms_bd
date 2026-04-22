package com.abdessalem.contratassurance.Services.ServicesImpl;

import com.abdessalem.contratassurance.Controller.UserClient;
import com.abdessalem.contratassurance.Entity.ClientDTO;
import com.abdessalem.contratassurance.Entity.DemandeContrat;
import com.abdessalem.contratassurance.Entity.StatutDemande;
import com.abdessalem.contratassurance.Repository.IDemandeContratRepository;
import com.abdessalem.contratassurance.Services.IServices.IDemandeContratService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class DemandeContratServiceImpl implements IDemandeContratService {
    private final IDemandeContratRepository repository;
    private final UserClient userClient;
    @Override
    public DemandeContrat ajouterDemande(DemandeContrat demande) {
        demande.setDateDemande(LocalDate.now());
        // 🔥 1. Vérifier client via microservice
        ClientDTO client = userClient.getClientById(demande.getClientId());

        if (client == null) {
            throw new RuntimeException("Client introuvable");
        }

        // 🔥 IMPORTANT
        demande.setStatut(StatutDemande.EN_ATTENTE);

        return repository.save(demande);
    }

    @Override
    public List<DemandeContrat> getAllDemandes() {
        return repository.findAll();
    }

    @Override
    public DemandeContrat changerStatut(Long id, StatutDemande nouveauStatut) {
        DemandeContrat demande = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Demande introuvable"));

        // 🔥 sécurité : éviter de modifier une demande déjà traitée
        if (demande.getStatut() != StatutDemande.EN_ATTENTE) {
            throw new RuntimeException("Demande déjà traitée");
        }

        demande.setStatut(nouveauStatut);

        return repository.save(demande);
    }
}
