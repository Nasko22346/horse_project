package dao;

import configuration.SessionFactoryUtil;
import dto.HorseProcedureDto;
import dto.IsHorseShodDto;
import entity.HorseProcedure;
import entity.IsHorseShod;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class IsHorseShodDao {
    public static void createIsHorseShod(IsHorseShodDto dto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            IsHorseShod isHorseShod = new IsHorseShod();
            isHorseShod.setHorseShod(dto.isHorseShod());

            session.persist(isHorseShod);
            transaction.commit();
        }
    }

    public static List<IsHorseShodDto> getAreHorsesShod() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.IsHorseShodDto(ihs.id, ihs.isHorseShod)" +
                            " FROM IsHorseShod ihs", IsHorseShodDto.class)
                    .getResultList();
        }
    }

    public static IsHorseShodDto getIsHorseShod(int id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.IsHorseShodDto(ihs.id, ihs.isHorseShod) " +
                            "FROM IsHorseShod ihs WHERE ihs.id = :id", IsHorseShodDto.class)
                    .setParameter("id", id)
                    .getSingleResult();
        }
    }

    public static void updateIsHorseShod(long id, IsHorseShodDto dto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            IsHorseShod isHorseShod = session.find(IsHorseShod.class, id);
            isHorseShod.setHorseShod(dto.isHorseShod());

            session.persist(isHorseShod);
            transaction.commit();
        }
    }

    public static void deleteIsHorseShod(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            IsHorseShod isHorseShod = session.find(IsHorseShod.class, id);
            session.remove(isHorseShod);
            transaction.commit();
        }
    }
}
