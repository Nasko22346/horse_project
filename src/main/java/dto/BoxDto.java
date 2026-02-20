package dto;

import enums.BoxType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@Setter
@ToString
@NotBlank(message = "Box number cannot be empty")
@Size(min = 1, max = 3, message = "Box number must be between 1 and 3 characters")
public class BoxDto {
    private long id;
    private String number;
    private BoxType boxType;
}
