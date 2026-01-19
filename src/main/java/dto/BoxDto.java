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
public class BoxDto {
    private long id;
    private String number;
    private BoxType boxType;
}
