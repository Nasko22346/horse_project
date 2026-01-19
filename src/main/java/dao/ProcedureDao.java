package dao;

import configuration.SessionFactoryUtil;
import dto.HorseDto;
import dto.HorseProcedureDto;
import dto.IsHorseShodDto;
import dto.ProcedureDto;
import entity.Horse;
import entity.HorseProcedure;
import entity.IsHorseShod;
import entity.Procedure;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.HashSet;
import java.util.List;

public class ProcedureDao {
    public static void createProcedure(ProcedureDto dto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Procedure procedure = new Procedure();
            procedure.setProcedureType(dto.getProcedureType());

            session.persist(procedure);
            transaction.commit();
        }
    }

    public static void createProcedureHorseProcedure(ProcedureDto procedureDto, HorseProcedureDto horseProcedureDto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Procedure procedure = new Procedure();
            procedure.setProcedureType(procedureDto.getProcedureType());

            HorseProcedure horseProcedure = new HorseProcedure();

            horseProcedure.setProcedure(procedure);

            procedure.setHorseProcedures(new HashSet<>());
            procedure.getHorseProcedures().add(horseProcedure);

            session.persist(procedure);
            session.persist(procedure);

            transaction.commit();
        }
    }

    public static List<ProcedureDto> getProcedures() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.ProcedureDto(p.id, p.procedureType)" +
                            " FROM Procedure p", ProcedureDto.class)
                    .getResultList();
        }
    }

    public static ProcedureDto getProcedure(int id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.ProcedureDto(p.id, p.procedureType) " +
                            "FROM Procedure p WHERE p.id = :id", ProcedureDto.class)
                    .setParameter("id", id)
                    .getSingleResult();
        }
    }

    public static void updateProcedure(long id, ProcedureDto dto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Procedure procedure = session.find(Procedure.class, id);
            procedure.setProcedureType(dto.getProcedureType());

            session.persist(procedure);
            transaction.commit();
        }
    }

    public static void deleteProcedure(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            Procedure procedure = session.find(Procedure.class, id);
            session.remove(procedure);
            transaction.commit();
        }
    }
}
