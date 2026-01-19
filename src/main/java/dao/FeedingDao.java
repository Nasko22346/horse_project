package dao;

import configuration.SessionFactoryUtil;
import dto.DoctorDto;
import dto.FeedingDto;
import dto.FeedingHasHorseDto;
import dto.HorseDto;
import entity.Doctor;
import entity.Feeding;
import entity.FeedingHasHorse;
import entity.Horse;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.HashSet;
import java.util.List;

public class FeedingDao {
    public static void createFeeding(FeedingDto dto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Feeding feeding = new Feeding();
            feeding.setFeedType(dto.getFeedType());

            session.persist(feeding);
            transaction.commit();
        }
    }

    public static void createFeedingFeedingHasHorse(FeedingDto feedingDto, FeedingHasHorseDto feedingHasHorseDto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Feeding feeding = new Feeding();
            feeding.setFeedType(feedingDto.getFeedType());

            FeedingHasHorse feedingHasHorse = new FeedingHasHorse();
            feedingHasHorse.setQuantity(feedingHasHorseDto.getQuantity());

            feedingHasHorse.setFeeding(feeding);

            feeding.setFeedingHasHorses(new HashSet<>());
            feeding.getFeedingHasHorses().add(feedingHasHorse);

            session.persist(feeding);
            session.persist(feeding);

            transaction.commit();
        }
    }

    public static List<FeedingDto> getFeedings() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.FeedingDto(f.id, f.feedType)" +
                            " FROM Feeding f", FeedingDto.class)
                    .getResultList();
        }
    }

    public static FeedingDto getFeeding(int id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.FeedingDto(f.id, f.feedType) " +
                            "FROM Feeding f WHERE f.id = :id", FeedingDto.class)
                    .setParameter("id", id)
                    .getSingleResult();
        }
    }

    public static void updateFeeding(long id, FeedingDto dto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Feeding feeding = session.find(Feeding.class, id);
            feeding.setFeedType(dto.getFeedType());

            session.persist(feeding);
            transaction.commit();
        }
    }

    public static void deleteFeeding(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            Feeding feeding = session.find(Feeding.class, id);
            session.remove(feeding);
            transaction.commit();
        }
    }
}
