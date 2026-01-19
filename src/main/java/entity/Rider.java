package entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "rider")
@NoArgsConstructor
@AllArgsConstructor@Getter
@Setter
@ToString(callSuper = true)
@DiscriminatorValue("RIDER")
public class Rider extends LivingBeing {
    @ManyToMany(mappedBy = "riders", cascade = CascadeType.PERSIST)
    private Set<Horse> horses;
}
