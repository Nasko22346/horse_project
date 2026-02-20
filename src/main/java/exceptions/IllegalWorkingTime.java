package exceptions;

import java.time.LocalDateTime;
import java.time.LocalTime;

public class IllegalWorkingTime extends Exception {
    private LocalDateTime beginsIn;
    private LocalDateTime endsIn;
    private LocalTime canBeginsIn;
    private LocalTime canEndsIn;

    public IllegalWorkingTime(String message, LocalDateTime beginsIn, LocalDateTime endsIn, LocalTime canBeginsIn, LocalTime canEndsIn) {
        super(message);
        this.canBeginsIn = canBeginsIn;
        this.canEndsIn = canEndsIn;
        this.beginsIn = beginsIn;
        this.endsIn = endsIn;
    }

    @Override
    public String toString() {
        return "IllegalWorkingTime{" +
                "beginsIn=" + beginsIn +
                ", endsIn=" + endsIn +
                ", canBeginsIn=" + canBeginsIn +
                ", canEndsIn=" + canEndsIn +
                '}';
    }
}
