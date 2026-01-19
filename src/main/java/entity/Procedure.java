package entity;

import enums.ProcedureType;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "medical_procedure")
@NoArgsConstructor
@AllArgsConstructor@Getter
@Setter
@ToString(callSuper = true)
public class Procedure extends BaseEntity {
    @Enumerated(EnumType.STRING)
    @Column(name = "procedure_type")
    private ProcedureType procedureType;

    @OneToMany(mappedBy = "procedure", cascade = CascadeType.PERSIST)
    private Set<HorseProcedure> horseProcedures;
}
