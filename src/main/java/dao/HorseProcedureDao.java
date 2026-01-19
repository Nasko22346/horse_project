package dao;

import configuration.SessionFactoryUtil;
import dto.HorseHasActivityDto;
import dto.HorseProcedureDto;
import entity.HorseHasActivity;
import entity.HorseProcedure;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class HorseProcedureDao {
    public static void createHorseProcedure(HorseProcedureDto dto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            HorseProcedure horseProcedure = new HorseProcedure();

            session.persist(horseProcedure);
            transaction.commit();
        }
    }

    public static List<HorseProcedureDto> getHorseProcedures() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.HorseProcedureDto(hp.id)" +
                            " FROM HorseProcedure hp", HorseProcedureDto.class)
                    .getResultList();
        }
    }

    public static HorseProcedureDto getHorseProcedure(int id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.HorseProcedureDto(hp.id) " +
                            "FROM HorseProcedure hp WHERE hp.id = :id", HorseProcedureDto.class)
                    .setParameter("id", id)
                    .getSingleResult();
        }
    }

    public static void updateHorseProcedure(long id, HorseProcedureDto dto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            HorseProcedure horseProcedure = session.find(HorseProcedure.class, id);

            session.persist(horseProcedure);
            transaction.commit();
        }
    }

    public static void deleteHorseProcedure(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            HorseProcedure horseProcedure = session.find(HorseProcedure.class, id);
            session.remove(horseProcedure);
            transaction.commit();
        }
    }
}
