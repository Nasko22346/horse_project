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
    private BigDecimal quantity;

    @ManyToOne(fetch = FetchType.LAZY)
    private Feeding feeding;

    @ManyToOne(fetch = FetchType.LAZY)
    private Horse horse;
}
