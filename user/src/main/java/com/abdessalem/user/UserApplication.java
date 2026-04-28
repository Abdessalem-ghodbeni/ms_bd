package com.abdessalem.user;

import com.abdessalem.user.Entity.Admin;
import com.abdessalem.user.Entity.Role;
import com.abdessalem.user.Entity.User;
import com.abdessalem.user.Repository.IAdminRepository;
import com.abdessalem.user.Repository.IUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@EnableDiscoveryClient
@SpringBootApplication
@EnableAspectJAutoProxy
@RequiredArgsConstructor

@EnableScheduling

//@ComponentScan(basePackages = {"com.abdessalem.user","com.abdessalem.user.CorsCongiguration"})
public class UserApplication implements CommandLineRunner {
    private final IUserRepository userRepository;
    private final IAdminRepository adminRepository;

    public static void main(String[] args) {
        SpringApplication.run(UserApplication.class, args);
    }
    @Override
    public void run(String... args) throws Exception {
        User adminAccount = userRepository.findByRole(Role.ADMIN);
        if (adminAccount == null) {
            Admin admin = new Admin();
            admin.setEmail("admin@esprit.tn");
            admin.setNom("admin");
            admin.setPrenom("admin");
            admin.setRole(Role.ADMIN);
            admin.setIsActive(true);   // ✅ actif + enabled dès la création
            admin.setPassword(new BCryptPasswordEncoder().encode("admin"));
            adminRepository.save(admin);
        } else if (!adminAccount.getIsActive()) {
            // ✅ Réactiver si jamais désactivé accidentellement
            adminAccount.setIsActive(true);
            userRepository.save(adminAccount);
        }
    }
}
