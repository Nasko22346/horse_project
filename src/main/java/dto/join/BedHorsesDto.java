package dto.join;

import dto.BedDto;
import dto.HorseDto;
import enums.BedType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.Set;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class BedHorsesDto {
    private long bedId;
    private BedType bedType;
    private BigDecimal numberOfBales;
    private Set<HorseDto> horses;
}
