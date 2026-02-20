package entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "horse")
@NoArgsConstructor
@AllArgsConstructor@Getter
@Setter
@ToString(callSuper = true)
public class Horse extends BaseEntity {
    @Column(name = "name")
    @NotBlank(message = "Horse name cannot be blank!")
    @Size(max = 20, message = "Horse name has to be with up to 20 characters!")
    @Pattern(regexp = "^([A-Z]).*", message = "Horse name has to start with capital latter!")
    private String name;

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
