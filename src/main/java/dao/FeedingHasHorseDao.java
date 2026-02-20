package dao;

import configuration.SessionFactoryUtil;
import dto.FeedingHasHorseDto;
import entity.FeedingHasHorse;
import entity.FeedingHasHorse_;
import exceptions.IllegalQuantity;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.math.BigDecimal;
import java.util.List;

public class FeedingHasHorseDao {
    public static void createFeedingHasHorse(FeedingHasHorseDto dto) throws IllegalQuantity {
        /*if (dto.getQuantity().compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalQuantity("Illegal feed quantity!",
                    dto.getQuantity(), BigDecimal.valueOf(0), BigDecimal.valueOf(2));

        if (dto.getQuantity().compareTo(BigDecimal.valueOf(2)) > 0)
            throw new IllegalQuantity("Too much feed!",
                    dto.getQuantity(), BigDecimal.valueOf(0), BigDecimal.valueOf(2));*/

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

    public static void updateFeedingHasHorse(long id, FeedingHasHorseDto dto) throws IllegalQuantity {
        if (dto.getQuantity().compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalQuantity("Illegal feed quantity!", dto.getQuantity(), BigDecimal.valueOf(0), BigDecimal.valueOf(2));

        if (dto.getQuantity().compareTo(BigDecimal.valueOf(2)) > 0)
            throw new IllegalQuantity("Too much feed!", dto.getQuantity(), BigDecimal.valueOf(0), BigDecimal.valueOf(2));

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

    public static List<FeedingHasHorseDto> feedingHasHorseDtoFindByQuantityBetween(BigDecimal bottom, BigDecimal top) {

        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<FeedingHasHorseDto> cr = cb.createQuery(FeedingHasHorseDto.class);
            Root<FeedingHasHorse> root = cr.from(FeedingHasHorse.class);
            cr.select(
                    cb.construct(
                            FeedingHasHorseDto.class,
                            root.get(FeedingHasHorse_.id),
                            root.get(FeedingHasHorse_.quantity)
                    )
            ).where(cb.between(root.get("quantity"), bottom, top));

            Query<FeedingHasHorseDto> query = session.createQuery(cr);
            return query.getResultList();
        }
    }

    public static List<FeedingHasHorseDto> findByIdAndQuantityGreaterThan(BigDecimal quantity) {
            try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
                CriteriaBuilder cb = session.getCriteriaBuilder();
                CriteriaQuery<FeedingHasHorseDto> cr = cb.createQuery(FeedingHasHorseDto.class);
                Root<FeedingHasHorse> root = cr.from(FeedingHasHorse.class);

                Predicate greaterThanQuantity = cb.greaterThan(root.get("quantity"), quantity);

                cr.select(
                        cb.construct(
                                FeedingHasHorseDto.class,
                                root.get(FeedingHasHorse_.id),
                                root.get(FeedingHasHorse_.quantity)
                        )
                ).where(cb.and(greaterThanQuantity));

                Query<FeedingHasHorseDto> query = session.createQuery(cr);
                return query.getResultList();
            }
    }
}
