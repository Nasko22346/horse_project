package entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "blacksmith")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString(callSuper = true)
public class Blacksmith extends BaseEntity{
    @Column(name = "name")
    @NotBlank(message = "Blacksmith name cannot be blank!")
    @Size(max = 20, message = "Blacksmith name has to be with up to 20 characters!")
    @Pattern(regexp = "^([A-Z]).*", message = "Blacksmith name has to start with capital latter!")
    private String name;

    @OneToMany(mappedBy = "blacksmith", cascade = jakarta.persistence.CascadeType.PERSIST)
    private Set<IsHorseShod> isHorseShods;
}
