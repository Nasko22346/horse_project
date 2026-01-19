package dto;

import enums.FeedType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class FeedingDto {
    private long id;
    private FeedType feedType;
}
