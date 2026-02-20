package entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "Trainer")
@NoArgsConstructor
@AllArgsConstructor@Getter
@Setter
@ToString(callSuper = true)
public class Trainer extends BaseEntity {
    @Column(name = "name")
    @NotBlank(message = "Trainer name cannot be blank!")
    @Size(max = 20, message = "Trainer name has to be with up to 20 characters!")
    @Pattern(regexp = "^([A-Z]).*", message = "Trainer name has to start with capital latter!")
    private String name;

    @Column(name = "working_days")
    private String workingDays;

    @OneToMany(mappedBy = "trainer", cascade = jakarta.persistence.CascadeType.PERSIST)
    private Set<Horse> horses;
}
