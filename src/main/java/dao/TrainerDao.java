package dao;

import configuration.SessionFactoryUtil;
import dto.BedDto;
import dto.HorseDto;
import dto.RiderDto;
import dto.TrainerDto;
import dto.join.BedHorsesDto;
import dto.join.TrainerHorseDto;
import entity.*;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class TrainerDao {
    public static void createTrainer(TrainerDto dto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Trainer trainer = new Trainer();
            trainer.setName(dto.getName());
            trainer.setWorkingDays(dto.getWorkingDays());

            session.persist(trainer);
            transaction.commit();
        }
    }

    public static void createTrainerHorse(TrainerDto trainerDto, HorseDto horseDto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Trainer trainer = new Trainer();
            trainer.setName(trainerDto.getName());
            trainer.setWorkingDays(trainerDto.getWorkingDays());

            Horse horse = new Horse();
            horse.setName(horseDto.getName());

            horse.setTrainer(trainer);
            trainer.setHorses(new HashSet<>());
            trainer.getHorses().add(horse);

            session.persist(trainer);
            session.persist(horse);

            transaction.commit();
        }
    }

    public static List<TrainerDto> getTrainers() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.TrainerDto(t.id, t.name, t.workingDays)" +
                            " FROM Trainer t", TrainerDto.class)
                    .getResultList();
        }
    }

    public static TrainerDto getTrainer(int id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.TrainerDto(t.id, t.name, t.workingDays) " +
                            "FROM Trainer t WHERE t.id = :id", TrainerDto.class)
                    .setParameter("id", id)
                    .getSingleResult();
        }
    }

    public static TrainerHorseDto getTrainerWithHorsesFetch(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Trainer trainer = session.createQuery(
                            "SELECT t FROM Trainer t " +
                                    "JOIN FETCH t.horses " +
                                    "WHERE t.id = :id",
                            Trainer.class)
                    .setParameter("id", id)
                    .getSingleResultOrNull();

            if (trainer == null) {
                return null;
            }

            Set<HorseDto> horseDtos = trainer.getHorses()
                    .stream()
                    .map(horse -> new HorseDto(horse.getId(), horse.getName()))
                    .collect(Collectors.toSet());

            return new TrainerHorseDto(trainer.getId(), trainer.getName(), trainer.getWorkingDays(), horseDtos);
        }
    }

    public static void updateTrainer(long id, TrainerDto dto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Trainer trainer = session.find(Trainer.class, id);
            trainer.setName(dto.getName());
            trainer.setWorkingDays(dto.getWorkingDays());

            session.persist(trainer);
            transaction.commit();
        }
    }

    public static void deleteTrainer(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            Trainer trainer = session.find(Trainer.class, id);
            session.remove(trainer);
            transaction.commit();
        }
    }

    public static List<TrainerDto> trainersWorkingOn(String workingDays) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<TrainerDto> cr = cb.createQuery(TrainerDto.class);
            Root<Trainer> root = cr.from(Trainer.class);

            cr.select(
                    cb.construct(
                            TrainerDto.class,
                            root.get(Trainer_.id),
                            root.get(Trainer_.name),
                            root.get(Trainer_.workingDays)
                    )
            ).where(cb.like(root.get(Trainer_.workingDays), "%" + workingDays + "%"));

            Query<TrainerDto> query = session.createQuery(cr);
            return query.getResultList();
        }
    }

    public static List<TrainerDto> trainersNotWorkingOn(String workingDays) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<TrainerDto> cr = cb.createQuery(TrainerDto.class);
            Root<Trainer> root = cr.from(Trainer.class);

            cr.select(
                    cb.construct(
                            TrainerDto.class,
                            root.get(Trainer_.id),
                            root.get(Trainer_.name),
                            root.get(Trainer_.workingDays)
                    )
            ).where(cb.notLike(root.get(Trainer_.workingDays), "%" + workingDays + "%"));

            Query<TrainerDto> query = session.createQuery(cr);
            return query.getResultList();
        }
    }
}
