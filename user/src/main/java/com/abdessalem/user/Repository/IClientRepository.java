package com.abdessalem.user.Repository;

import com.abdessalem.user.Entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IClientRepository extends JpaRepository<Client,Long> {
}
