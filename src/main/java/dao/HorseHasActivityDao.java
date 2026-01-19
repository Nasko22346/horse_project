package dao;

import configuration.SessionFactoryUtil;
import dto.HorseDto;
import dto.HorseHasActivityDto;
import entity.Horse;
import entity.HorseHasActivity;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class HorseHasActivityDao {
    public static void createHorseHasActivity(HorseHasActivityDto dto) {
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

    public static void updateHorseHasActivity(long id, HorseHasActivityDto dto) {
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
}
