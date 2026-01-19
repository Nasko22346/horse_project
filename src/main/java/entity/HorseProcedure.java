package entity;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "horse_procedure")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString(callSuper = true)
public class HorseProcedure extends BaseEntity {
    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    private Procedure procedure;

    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    private Horse horse;

    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    private Doctor doctor;
}
