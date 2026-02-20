package entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "feeding_has_horse")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString(callSuper = true)
public class FeedingHasHorse extends BaseEntity {
    @Column(name = "quantity")
    //@DecimalMin(value = "0.00", message = "The feed has to be more than or equal to 0.00", inclusive = true)
    //@DecimalMax(value = "2.00", message = "The feed has to be less than or equal to 2.00")
    //@Digits(integer = 1, fraction = 2, message = "The feed has to be with 1 digits before and 2 digits after the decimal separator!")
    private BigDecimal quantity;

    @ManyToOne(fetch = FetchType.LAZY)
    private Feeding feeding;

    @ManyToOne(fetch = FetchType.LAZY)
    private Horse horse;
}
