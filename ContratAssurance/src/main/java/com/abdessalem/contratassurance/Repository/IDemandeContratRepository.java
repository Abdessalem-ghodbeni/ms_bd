package com.abdessalem.contratassurance.Repository;

import com.abdessalem.contratassurance.Entity.DemandeContrat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IDemandeContratRepository extends JpaRepository<DemandeContrat,Long> {
}
