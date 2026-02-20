package dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class FeedingHasHorseDto {
    private long id;

    @DecimalMin(value = "0.00", message = "The feed has to be more than or equal to 0.00", inclusive = true)
    @DecimalMax(value = "2.00", message = "The feed has to be less than or equal to 2.00")
    @Digits(integer = 1, fraction = 2, message = "The feed has to be with 1 digits before and 2 digits after the decimal separator!")
    private BigDecimal quantity;
}

