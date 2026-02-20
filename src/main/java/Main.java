import dao.HorseHasActivityDao;
import dto.HorseHasActivityDto;
import exceptions.IllegalQuantity;
import exceptions.IllegalWorkingTime;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) throws IllegalQuantity, IllegalWorkingTime {
        //Session session = SessionFactoryUtil.getSessionFactory().openSession();

        HorseHasActivityDao.activityStartsAfter(LocalDateTime.of(2026, 2, 17, 8, 40))
                .forEach(System.out::println);

        /*TrainerDao.trainersNotWorkingOn("Friday")
                .forEach(System.out::println);*/

        /*TrainerDao.trainersWorkingOn("Friday")
                .forEach(System.out::println);*/

        /*FeedingHasHorseDao.findByIdAndQuantityGreaterThan(BigDecimal.valueOf(0.5))
                .forEach(System.out::println);*/

        /*FeedingHasHorseDao.feedingHasHorseDtoFindByQuantityBetween(BigDecimal.valueOf(0.5), BigDecimal.valueOf(1))
                .forEach(System.out::println);*/
    }
}
