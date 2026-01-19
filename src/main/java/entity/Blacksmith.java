package entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "blacksmith")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString(callSuper = true)
@DiscriminatorValue( "BLACKSMITH")
public class Blacksmith extends LivingBeing {
    @OneToMany(mappedBy = "blacksmith", cascade = jakarta.persistence.CascadeType.PERSIST)
    private Set<IsHorseShod> isHorseShods;
}
