package entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "doctor")
@NoArgsConstructor
@AllArgsConstructor@Getter
@Setter
@ToString(callSuper = true)
@DiscriminatorValue("DOCTOR")
public class Doctor extends LivingBeing {
    @OneToMany(mappedBy = "doctor", cascade = jakarta.persistence.CascadeType.PERSIST)
    private Set<HorseProcedure> horseProcedures;
}
