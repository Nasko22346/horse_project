package dao;

import configuration.SessionFactoryUtil;
import dto.ProcedureDto;
import dto.RiderDto;
import entity.Procedure;
import entity.Rider;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class RiderDao extends GenericDao<Rider, Long> {
    public RiderDao(Class<Rider> baseClass) {
        super(baseClass);
    }
    /*public static void createRider(RiderDto dto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Rider rider = new Rider();
            rider.setName(dto.getName());

            session.persist(rider);
            transaction.commit();
        }
    }

    public static List<RiderDto> getRiders() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.RiderDto(r.id, r.name)" +
                            " FROM Rider r", RiderDto.class)
                    .getResultList();
        }
    }

    public static RiderDto getRider(int id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.RiderDto(r.id, r.name) " +
                            "FROM Rider r WHERE r.id = :id", RiderDto.class)
                    .setParameter("id", id)
                    .getSingleResult();
        }
    }

    public static void updateRider(long id, RiderDto dto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Rider rider = session.find(Rider.class, id);
            rider.setName(dto.getName());

            session.persist(rider);
            transaction.commit();
        }
    }

    public static void deleteRider(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            Rider rider = session.find(Rider.class, id);
            session.remove(rider);
            transaction.commit();
        }
    }*/
}
