package dao;

import configuration.SessionFactoryUtil;
import dto.BoxDto;
import dto.HorseDto;
import dto.join.BoxHorseDto;
import entity.*;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class BoxDao {
    public static void createBox(BoxDto dto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Box box = new Box();
            box.setNumber(dto.getNumber());
            box.setBoxType(dto.getBoxType());

            session.persist(box);
            transaction.commit();
        }
    }

    public static void createBoxHorse(BoxDto boxDto, HorseDto horseDto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Box box = new Box();
            box.setNumber(boxDto.getNumber());
            box.setBoxType(boxDto.getBoxType());

            Horse horse = new Horse();
            horse.setName(horseDto.getName());

            horse.setBox(box);
            box.setHorse(horse);

            session.persist(box);
            session.persist(horse);

            transaction.commit();
        }
    }

    public static List<BoxDto> getBoxes() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.BoxDto(b.id, b.number, b.boxType)" +
                            " FROM Box b", BoxDto.class)
                    .getResultList();
        }
    }

    public static BoxDto getBox(int id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.BoxDto(b.id, b.number, b.boxType) " +
                            "FROM Box b WHERE b.id = :id", BoxDto.class)
                    .setParameter("id", id)
                    .getSingleResult();
        }
    }

    public static BoxHorseDto getBoxWithHorsesFetch(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Box box = session.createQuery(
                            "SELECT b FROM Box b " +
                                    "JOIN FETCH b.horse " +
                                    "WHERE b.id = :id",
                            Box.class)
                    .setParameter("id", id)
                    .getSingleResultOrNull();

            if (box == null) {
                return null;
            }

            Horse horse = box.getHorse();
            HorseDto horseDto = horse != null
                    ? new HorseDto(horse.getId(), horse.getName())
                    : null;

            return new BoxHorseDto(box.getId(), box.getNumber(), box.getBoxType(), horseDto);
        }
    }

    public static void updateBox(long id, BoxDto dto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Box box = session.find(Box.class, id);
            box.setBoxType(dto.getBoxType());
            box.setNumber(dto.getNumber());

            session.persist(box);
            transaction.commit();
        }
    }

    public static void deleteBox(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            Box box = session.find(Box.class, id);
            session.remove(box);
            transaction.commit();
        }
    }
}
