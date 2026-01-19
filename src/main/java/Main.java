import configuration.SessionFactoryUtil;
import dao.*;
import dto.*;
import dto.join.BedHorsesDto;
import entity.FeedingHasHorse;
import enums.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.Session;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        //Session session = SessionFactoryUtil.getSessionFactory().openSession();

        //HorseDto horse = new HorseDto(1, "Gamen");
        //HorseDto horse1 = new HorseDto(2, "Neverland");
        //HorseDto horse2 = new HorseDto(3, "Dantes");
        //HorseDto horse3 = new HorseDto(4, "Elizandar");
        //HorseDto horse4 = new HorseDto(5, "Brooklyn");
        //HorseDto horse5 = new HorseDto(6, "Cisco Kid");

        //BedDto bed = new BedDto(7, BedType.SAWDUST, BigDecimal.valueOf(2));
        //BedDto bed1 = new BedDto(2, BedType.STRAW, BigDecimal.valueOf(2));

        //BoxDto box = new BoxDto(1, "34", BoxType.WITH_WINDOW);

        TrainerDto trainer = new TrainerDto(1, "Rayko", "From Thursday to Saturday");

        //FeedingHasHorseDto feedingHasHorseDto = new FeedingHasHorseDto(1, BigDecimal.valueOf(1.5));

        //FeedingDto feedingDto = new FeedingDto(1, FeedType.FODDER);

        //FeedingDao.createFeedingFeedingHasHorse(feedingDto, feedingHasHorseDto);

        //BedHorsesDto bedHorsesDto = new BedHorsesDto(1, BedType.SAWDUST, BigDecimal.valueOf(2), null);
        //System.out.println(BedDao.getBedWithHorsesFetch(1));
        //BedDao.createBedHorse(bed, horse);

        //System.out.println(BedDao.getBedWithHorsesFetch(7));

        //TrainerDao.createTrainerHorse(trainer, horse3);
    }
}
