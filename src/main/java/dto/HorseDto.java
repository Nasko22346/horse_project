package dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@AllArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class HorseDto {
    private long id;

    @NotBlank(message = "Horse name cannot be blank!")
    @Size(max = 20, message = "Horse name has to be with up to 20 characters!")
    @Pattern(regexp = "^([A-Z]).*", message = "Horse name has to start with capital latter!")
    private String name;
}
