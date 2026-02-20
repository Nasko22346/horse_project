package entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "rider")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString(callSuper = true)
public class Rider extends BaseEntity {
    @Column(name = "name")
    @NotBlank(message = "Rider name cannot be blank!")
    @Size(max = 20, message = "Rider name has to be with up to 20 characters!")
    @Pattern(regexp = "^([A-Z]).*", message = "Rider name has to start with capital latter!")
    private String name;

    @ToString.Exclude
    @ManyToMany(mappedBy = "riders", cascade = CascadeType.PERSIST)
    private Set<Horse> horses;
}
