package entity;

import enums.ActivityType;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "activity")
@NoArgsConstructor
@AllArgsConstructor@Getter
@Setter
@ToString(callSuper = true)
public class Activity extends BaseEntity {
    @Enumerated(EnumType.STRING)
    @Column(name = "activity_type")
    private ActivityType activityType;

    @OneToMany(mappedBy = "activity", cascade = CascadeType.PERSIST)
    private Set<HorseHasActivity> horseHasActivities;
}
