package com.abdessalem.user.Entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

import java.io.Serializable;

@Entity
@DiscriminatorValue("CLIENT")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Client")
public class Client extends User  implements Serializable {

    private String adresse;
    private String numeroPermis;
}