package dto;

import enums.ProcedureType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class ProcedureDto {
    private long id;
    private ProcedureType procedureType;
}
