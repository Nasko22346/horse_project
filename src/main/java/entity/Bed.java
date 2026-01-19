package entity;

import enums.BedType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.Set;

@Entity
@Table(name = "bed")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString(callSuper = true)
public class Bed extends BaseEntity {
    @Enumerated(EnumType.STRING)
    @Column(name = "bed_type")
    private BedType bedType;

    @Column(name = "number_of_bales")
    private BigDecimal numberOfBales;

    @OneToMany(mappedBy = "bed", cascade = CascadeType.PERSIST)
    @ToString.Exclude
    private Set<Horse> horses;
}
