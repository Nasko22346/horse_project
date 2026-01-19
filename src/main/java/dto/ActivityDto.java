package dto;

import enums.ActivityType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class ActivityDto {
    private long id;
    private ActivityType activityType;
}
