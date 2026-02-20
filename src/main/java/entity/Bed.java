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
    //@DecimalMin(value = "0.00", message = "The bale has to be more than or equal to 0.00", inclusive = true)
    //@DecimalMax(value = "2.00", message = "The bale has to be less than or equal to 2.00")
    //@Digits(integer = 1, fraction = 2, message = "The bale has to be with 1 digits before and 2 digits after the decimal separator!")
    private BigDecimal numberOfBales;

    @OneToMany(mappedBy = "bed", cascade = CascadeType.PERSIST)
    @ToString.Exclude
    private Set<Horse> horses;
}
