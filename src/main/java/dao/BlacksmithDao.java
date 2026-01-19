package dao;

import configuration.SessionFactoryUtil;
import dto.*;
import entity.*;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.HashSet;
import java.util.List;

public class BlacksmithDao {
    public static void createBlacksmith(BlacksmithDto dto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Blacksmith blacksmith = new Blacksmith();
            blacksmith.setName(dto.getName());

            session.persist(blacksmith);
            transaction.commit();
        }
    }

    public static void createBlacksmithIsHorseShod(BlacksmithDto blacksmithDto, IsHorseShodDto isHorseShodDto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Blacksmith blacksmith = new Blacksmith();
            blacksmith.setName(blacksmithDto.getName());

            IsHorseShod isHorseShod = new IsHorseShod();
            isHorseShod.setHorseShod(isHorseShodDto.isHorseShod());

            isHorseShod.setBlacksmith(blacksmith);

            blacksmith.setIsHorseShods(new HashSet<>());
            blacksmith.getIsHorseShods().add(isHorseShod);

            session.persist(blacksmith);
            session.persist(blacksmith);

            transaction.commit();
        }
    }

    public static List<BlacksmithDto> getBlacksmiths() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.BlacksmithDto(b.id, b.name)" +
                            " FROM Blacksmith b", BlacksmithDto.class)
                    .getResultList();
        }
    }

    public static BlacksmithDto getBlacksmith(int id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.BlacksmithDto(b.id, b.name) " +
                            "FROM Blacksmith b WHERE b.id = :id", BlacksmithDto.class)
                    .setParameter("id", id)
                    .getSingleResult();
        }
    }

    public static void updateBlacksmith(long id, BlacksmithDto dto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Blacksmith blacksmith = session.find(Blacksmith.class, id);
            blacksmith.setName(dto.getName());

            session.persist(blacksmith);
            transaction.commit();
        }
    }

    public static void deleteBlacksmith(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            Blacksmith blacksmith = session.find(Blacksmith.class, id);
            session.remove(blacksmith);
            transaction.commit();
        }
    }
}
