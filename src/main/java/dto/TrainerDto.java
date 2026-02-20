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
public class TrainerDto {
    private long id;

    @NotBlank(message = "Trainer name cannot be blank!")
    @Size(max = 20, message = "Trainer name has to be with up to 20 characters!")
    @Pattern(regexp = "^([A-Z]).*", message = "Trainer name has to start with capital latter!")
    private String name;

    private String workingDays;
}
