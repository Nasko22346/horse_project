package entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "doctor")
@NoArgsConstructor
@AllArgsConstructor@Getter
@Setter
@ToString(callSuper = true)
public class Doctor extends BaseEntity {
    @Column(name = "name")
    @NotBlank(message = "Doctor name cannot be blank!")
    @Size(max = 20, message = "Doctor name has to be with up to 20 characters!")
    @Pattern(regexp = "^([A-Z]).*", message = "Doctor name has to start with capital latter!")
    private String name;

    @OneToMany(mappedBy = "doctor", cascade = jakarta.persistence.CascadeType.PERSIST)
    private Set<HorseProcedure> horseProcedures;
}
