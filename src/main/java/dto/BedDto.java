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

    //@DecimalMin(value = "0.00", message = "The bale has to be more than or equal to 0.00", inclusive = true)
    //@DecimalMax(value = "2.00", message = "The bale has to be less than or equal to 2.00")
    //@Digits(integer = 1, fraction = 2, message = "The bale has to be with 1 digits before and 2 digits after the decimal separator!")
    private BigDecimal numberOfBales;
}
