package com.abdessalem.contratassurance.Entity;

import com.abdessalem.contratassurance.Entity.Role;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class ClientDTO implements Serializable {

    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String  role;
    private String adresse;
    private String numeroPermis;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    @JsonProperty("active")
    private boolean isActive;
}
