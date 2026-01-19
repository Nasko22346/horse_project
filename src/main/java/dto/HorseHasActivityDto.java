package dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class HorseHasActivityDto {
    private long id;
    private LocalDateTime beginsIn;
    private LocalDateTime endsIn;
}
