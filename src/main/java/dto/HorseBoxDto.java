package dto;

import enums.BoxType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class HorseBoxDto {
    private long horseId;
    private String horseName;
    private long boxId;
    private String boxNumber;
    private BoxType boxType;
}
