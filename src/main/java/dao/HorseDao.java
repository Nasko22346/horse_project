package dao;

import configuration.SessionFactoryUtil;
import dto.*;
import dto.HorseBoxDto;
import entity.*;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.HashSet;
import java.util.List;

public class HorseDao {
    public static void createHorse(HorseDto dto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Horse horse = new Horse();
            horse.setName(dto.getName());

            session.persist(horse);
            transaction.commit();
        }
    }

    public static void createHorseFeedingHasHorse(HorseDto horseDto, FeedingHasHorseDto feedingHasHorseDto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Horse horse = new Horse();
            horse.setName(horseDto.getName());

            FeedingHasHorse feedingHasHorse = new FeedingHasHorse();
            feedingHasHorse.setQuantity(feedingHasHorseDto.getQuantity());

            feedingHasHorse.setHorse(horse);

            horse.setFeedingHasHorses(new HashSet<>());
            horse.getFeedingHasHorses().add(feedingHasHorse);

            session.persist(horse);
            session.persist(horse);

            transaction.commit();
        }
    }

    public static void createHorseHorseHasActivity(HorseDto horseDto, HorseHasActivityDto horseHasActivityDto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Horse horse = new Horse();
            horse.setName(horseDto.getName());

            HorseHasActivity horseHasActivity = new HorseHasActivity();
            horseHasActivity.setBeginsIn(horseHasActivityDto.getBeginsIn());
            horseHasActivity.setEndsIn(horseHasActivityDto.getEndsIn());

            horseHasActivity.setHorse(horse);

            horse.setHorseHasActivities(new HashSet<>());
            horse.getHorseHasActivities().add(horseHasActivity);

            session.persist(horse);
            session.persist(horse);

            transaction.commit();
        }
    }

    public static void createHorseIsHorseSod(HorseDto horseDto, IsHorseShodDto isHorseShodDto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Horse horse = new Horse();
            horse.setName(horseDto.getName());

            IsHorseShod isHorseShod = new IsHorseShod();
            isHorseShod.setHorseShod(isHorseShodDto.isHorseShod());

            horse.setIsHorseShod(isHorseShod);
            isHorseShod.setHorse(horse);

            session.persist(isHorseShod);
            session.persist(horse);

            transaction.commit();
        }
    }

    public static void createHorseHorseProcedure(HorseDto horseDto, HorseProcedureDto horseProcedureDto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Horse horse = new Horse();
            horse.setName(horseDto.getName());

            HorseProcedure horseProcedure = new HorseProcedure();

            horseProcedure.setHorse(horse);

            horse.setHorseProcedures(new HashSet<>());
            horse.getHorseProcedures().add(horseProcedure);

            session.persist(horse);
            session.persist(horse);

            transaction.commit();
        }
    }

    public static List<HorseDto> getHorses() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.HorseDto(h.id, h.name)" +
                            " FROM Horse h", HorseDto.class)
                    .getResultList();
        }
    }

    public static HorseDto getHorse(int id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.HorseDto(h.id, h.name) " +
                            "FROM Horse h WHERE h.id = :id", HorseDto.class)
                    .setParameter("id", id)
                    .getSingleResult();
        }
    }

    public static List<HorseBoxDto> getHorseBoxes() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.HorseBoxDto(h.id, h.name, b.id, b.number, b.boxType)" +
                            " FROM Box b" +
                            " join b.horse h", HorseBoxDto.class)
                    .getResultList();
        }
    }

    public static void updateHorse(long id, HorseDto dto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Horse horse = session.find(Horse.class, id);
            horse.setName(dto.getName());

            session.persist(horse);
            transaction.commit();
        }
    }

    public static void deleteHorse(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            Horse horse = session.find(Horse.class, id);
            session.remove(horse);
            transaction.commit();
        }
    }
}
