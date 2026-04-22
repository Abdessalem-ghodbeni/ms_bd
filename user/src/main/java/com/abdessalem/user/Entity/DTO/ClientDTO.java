package com.abdessalem.user.Entity.DTO;



import com.abdessalem.user.Entity.Role;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientDTO implements Serializable {

    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String role;

    private String adresse;
    private String numeroPermis;

    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    private boolean isActive;
}