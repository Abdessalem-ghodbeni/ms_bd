package com.abdessalem.contratassurance.Controller;

import com.abdessalem.contratassurance.Entity.ClientDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "user")

public interface UserClient {

    @GetMapping("/user/auth/client/{id}")
    ClientDTO getClientById(@PathVariable Long id);

}