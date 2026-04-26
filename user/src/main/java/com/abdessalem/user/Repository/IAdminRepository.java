package com.abdessalem.user.Repository;

import com.abdessalem.user.Entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IAdminRepository extends JpaRepository<Admin,Long> {
}
