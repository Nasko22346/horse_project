package entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.PastOrPresent;
import lombok.*;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "horse_has_activity")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString(callSuper = true)
public class HorseHasActivity extends BaseEntity {
    @Column(name = "begins_in")
    @PastOrPresent(message = "Begin date cannot be in the past")
    private LocalDateTime beginsIn;

    @Column(name = "ends_in")
    @PastOrPresent(message = "End date cannot be in the past")
    private LocalDateTime endsIn;

    @ManyToOne(fetch = FetchType.LAZY)
    private Horse horse;

    @ManyToOne(fetch = FetchType.LAZY)
    private Activity activity;
}
