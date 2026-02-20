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
public class RiderDto {
    private long id;

    @NotBlank(message = "Rider name cannot be blank!")
    @Size(max = 20, message = "Rider name has to be with up to 20 characters!")
    @Pattern(regexp = "^([A-Z]).*", message = "Rider name has to start with capital latter!")
    private String name;
}
