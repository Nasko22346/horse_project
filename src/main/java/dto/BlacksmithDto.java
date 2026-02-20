package dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class BlacksmithDto {
    private long id;

    @NotBlank(message = "Blacksmith name cannot be blank!")
    @Size(max = 20, message = "Blacksmith name has to be with up to 20 characters!")
    @Pattern(regexp = "^([A-Z]).*", message = "Blacksmith name has to start with capital latter!")
    private String name;
}
