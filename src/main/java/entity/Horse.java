package entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "horse")
@NoArgsConstructor
@AllArgsConstructor@Getter
@Setter
@ToString(callSuper = true)
@DiscriminatorValue("HORSE")
public class Horse extends LivingBeing {
    @OneToOne(fetch = FetchType.LAZY)
    private Box box;

    @ManyToOne(fetch = FetchType.LAZY)
    private Bed bed;

    @ManyToMany
    private Set<Rider> riders;

    @ManyToOne(fetch = FetchType.LAZY)
    private Trainer trainer;

    @OneToMany(mappedBy = "horse", cascade = CascadeType.PERSIST)
    private Set<FeedingHasHorse> feedingHasHorses;

    @OneToMany(mappedBy = "horse", cascade = CascadeType.PERSIST)
    private Set<HorseHasActivity> horseHasActivities;

    @OneToOne(mappedBy = "horse", fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    private IsHorseShod isHorseShod;

    @OneToMany(mappedBy = "horse", cascade = CascadeType.PERSIST)
    private Set<HorseProcedure> horseProcedures;
}
