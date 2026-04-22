package com.abdessalem.user.Repository;

import com.abdessalem.user.Entity.Agent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IAgentRepository extends JpaRepository<Agent,Long> {
}
