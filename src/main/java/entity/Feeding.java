package entity;

import enums.FeedType;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "feeding")
@NoArgsConstructor
@AllArgsConstructor@Getter
@Setter
@ToString(callSuper = true)
public class Feeding extends BaseEntity {
    @Enumerated(EnumType.STRING)
    @Column(name = "feed_type")
    private FeedType feedType;

    @OneToMany(mappedBy = "feeding", cascade = CascadeType.PERSIST)
    private Set<FeedingHasHorse> feedingHasHorses;
}
