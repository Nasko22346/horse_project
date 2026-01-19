package dao;

import configuration.SessionFactoryUtil;
import dto.FeedingHasHorseDto;
import entity.FeedingHasHorse;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.math.BigDecimal;
import java.util.List;

public class FeedingHasHorseDao {
    public static void createFeedingHasHorse(FeedingHasHorseDto dto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            FeedingHasHorse feedingHasHorse = new FeedingHasHorse();
            feedingHasHorse.setQuantity(dto.getQuantity());

            session.persist(feedingHasHorse);
            transaction.commit();
        }
    }

    public static List<FeedingHasHorseDto> getFeedingsHasHorses() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.FeedingHasHorseDto(fh.id, fh.quantity)" +
                            " FROM FeedingHasHorse fh", FeedingHasHorseDto.class)
                    .getResultList();
        }
    }

    public static FeedingHasHorseDto getFeedingHasHorse(int id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.FeedingHasHorseDto(fh.id, fh.quantity) " +
                            "FROM FeedingHasHorse fh WHERE fh.id = :id", FeedingHasHorseDto.class)
                    .setParameter("id", id)
                    .getSingleResult();
        }
    }

    public static void updateFeedingHasHorse(long id, FeedingHasHorseDto dto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            FeedingHasHorse feedingHasHorse = session.find(FeedingHasHorse.class, id);
            feedingHasHorse.setQuantity(dto.getQuantity());

            session.persist(feedingHasHorse);
            transaction.commit();
        }
    }

    public static void deleteFeedingHasHorse(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            FeedingHasHorse feedingHasHorse = session.find(FeedingHasHorse.class, id);
            session.remove(feedingHasHorse);
            transaction.commit();
        }
    }

    /*public static List<FeedingHasHorseDto> feedingHasHorseDtoFindByQuantityBetween(BigDecimal bottom,BigDecimal top) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<FeedingHasHorseDto> cr = cb.createQuery(FeedingHasHorseDto.class);
            Root<FeedingHasHorse> root = cr.from(FeedingHasHorse.class);
            cr.select(
                    cb.construct(
                            FeedingHasHorseDto.class,
                            root.get(FeedingHasHorse_.quantity)
                    )
            ).where(cb.between(root.get("quantity"), bottom, top));

            Query<FeedingHasHorseDto> query = session.createQuery(cr);
            return query.getResultList();
        }
    }*/
}
