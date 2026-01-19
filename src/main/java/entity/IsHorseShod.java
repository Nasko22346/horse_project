package entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "is_horse_shod")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString(callSuper = true)
public class IsHorseShod extends BaseEntity {
    @Column(name = "is_horse_shod")
    private boolean isHorseShod;

    @OneToOne(fetch = jakarta.persistence.FetchType.LAZY)
    private Horse horse;

    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    private Blacksmith blacksmith;
}
