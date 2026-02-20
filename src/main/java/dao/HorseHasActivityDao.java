package dao;

import configuration.SessionFactoryUtil;
import dto.HorseDto;
import dto.HorseHasActivityDto;
import entity.Horse;
import entity.HorseHasActivity;
import entity.HorseHasActivity_;
import exceptions.IllegalWorkingTime;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public class HorseHasActivityDao {
    public static void createHorseHasActivity(HorseHasActivityDto dto) throws IllegalWorkingTime {
        if (dto.getBeginsIn().toLocalTime().isBefore(LocalTime.of(8, 0)))
            throw new IllegalWorkingTime("It is too early for activities.",
                    dto.getBeginsIn(), dto.getEndsIn(),
                    LocalTime.of(8, 0), LocalTime.of(18, 0));

        if (dto.getBeginsIn().toLocalTime().isAfter(LocalTime.of(18, 0)))
            throw new IllegalWorkingTime("The riding center is closing.",
                    dto.getBeginsIn(), dto.getEndsIn(),
                    LocalTime.of(8, 0), LocalTime.of(18, 0));

        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            HorseHasActivity horseHasActivity = new HorseHasActivity();
            horseHasActivity.setBeginsIn(dto.getBeginsIn());
            horseHasActivity.setEndsIn(dto.getEndsIn());

            session.persist(horseHasActivity);
            transaction.commit();
        }
    }

    public static List<HorseHasActivityDto> getHorseHasActivities() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.HorseHasActivityDto(ha.id, ha.beginsIn, ha.endsIn)" +
                            " FROM HorseHasActivity ha", HorseHasActivityDto.class)
                    .getResultList();
        }
    }

    public static HorseHasActivityDto getHorseHasActivity(int id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.HorseHasActivityDto(ha.id, ha.beginsIn, ha.endsIn) " +
                            "FROM HorseHasActivity ha WHERE ha.id = :id", HorseHasActivityDto.class)
                    .setParameter("id", id)
                    .getSingleResult();
        }
    }

    public static void updateHorseHasActivity(long id, HorseHasActivityDto dto) throws IllegalWorkingTime {
        if (dto.getBeginsIn().toLocalTime().isBefore(LocalTime.of(8, 0)))
            throw new IllegalWorkingTime("It is too early for activities.",
                    dto.getBeginsIn(), dto.getEndsIn(),
                    LocalTime.of(8, 0), LocalTime.of(18, 0));

        if (dto.getBeginsIn().toLocalTime().isAfter(LocalTime.of(18, 0)))
            throw new IllegalWorkingTime("The riding center is closing.",
                    dto.getBeginsIn(), dto.getEndsIn(),
                    LocalTime.of(8, 0), LocalTime.of(18, 0));

        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            HorseHasActivity horseHasActivity = session.find(HorseHasActivity.class, id);
            horseHasActivity.setBeginsIn(dto.getBeginsIn());
            horseHasActivity.setEndsIn(dto.getEndsIn());

            session.persist(horseHasActivity);
            transaction.commit();
        }
    }

    public static void deleteHorseHasActivity(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            HorseHasActivity horseHasActivity = session.find(HorseHasActivity.class, id);
            session.remove(horseHasActivity);
            transaction.commit();
        }
    }

    public static List<HorseHasActivityDto> activityStartsAfter(LocalDateTime time) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<HorseHasActivityDto> cr = cb.createQuery(HorseHasActivityDto.class);
            Root<HorseHasActivity> root = cr.from(HorseHasActivity.class);

            cr.select(
                    cb.construct(
                            HorseHasActivityDto.class,
                            root.get(HorseHasActivity_.id),
                            root.get(HorseHasActivity_.beginsIn),
                            root.get(HorseHasActivity_.endsIn)
                    )
            ).where(cb.greaterThan(root.get("beginsIn"), time));
            //root.get(HorseHasActivity_.beginsIn)
            //cr.select(root).where(cb.greaterThan(root.get("foundationDate"), localDate));

            Query<HorseHasActivityDto> query = session.createQuery(cr);
            return query.getResultList();
        }
    }
}
