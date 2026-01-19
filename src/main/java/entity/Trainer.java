package entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "Trainer")
@NoArgsConstructor
@AllArgsConstructor@Getter
@Setter
@ToString(callSuper = true)
@DiscriminatorValue("TRAINER")
public class Trainer extends LivingBeing {
    @Column(name = "working_days")
    private String workingDays;

    @OneToMany(mappedBy = "trainer", cascade = jakarta.persistence.CascadeType.PERSIST)
    private Set<Horse> horses;
}
