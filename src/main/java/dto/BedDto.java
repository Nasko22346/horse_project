package dto;

import enums.BedType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class BedDto {
    private long id;
    private BedType bedType;
    private BigDecimal numberOfBales;
}
