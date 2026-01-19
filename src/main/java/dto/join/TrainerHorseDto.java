package dto.join;

import dto.HorseDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Set;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class TrainerHorseDto {
    private long trainerId;
    private String trainerName;
    private String workingDays;
    private Set<HorseDto> horses;
}
