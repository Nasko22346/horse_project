package entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "d_type")
@DiscriminatorValue("living_being")
public class LivingBeing extends BaseEntity{
    private String name;
}
