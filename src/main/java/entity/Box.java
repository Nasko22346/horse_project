package entity;

import enums.BoxType;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;
import jakarta.validation.constraints.NotBlank;


@Entity
@Table(name = "box")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString(callSuper = true)
public class Box extends BaseEntity {
    @Column(name = "number")
    @NotBlank(message = "Box number cannot be empty")
    @Size(min = 1, max = 3, message = "Box number must be between 1 and 3 characters")
    private String number;

    @Enumerated(EnumType.STRING)
    @Column(name = "box_type")
    private BoxType boxType;

    @OneToOne(mappedBy = "box", fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    private Horse horse;
}
