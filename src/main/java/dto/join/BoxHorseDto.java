package dto.join;

import dto.HorseDto;
import enums.BoxType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class BoxHorseDto {
    private long boxId;
    private String number;
    private BoxType boxType;
    private HorseDto horse;
}
