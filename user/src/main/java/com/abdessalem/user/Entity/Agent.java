package com.abdessalem.user.Entity;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

import java.io.Serializable;

@Entity
@DiscriminatorValue("AGENT")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Agent")
public class Agent extends User  implements Serializable {
    private String matricule;
    private String agence;

}