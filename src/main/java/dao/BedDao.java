package dao;

import configuration.SessionFactoryUtil;
import dto.BedDto;
import dto.HorseDto;
import dto.join.BedHorsesDto;
import entity.Bed;
import entity.Horse;
import exceptions.IllegalQuantity;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class BedDao {
    public static void createBed(BedDto dto) throws IllegalQuantity {
        if (dto.getNumberOfBales().compareTo(BigDecimal.ZERO) < 1)
            throw new IllegalQuantity("The horse should has a bed!", dto.getNumberOfBales(), BigDecimal.valueOf(0), BigDecimal.valueOf(2));

        if (dto.getNumberOfBales().compareTo(BigDecimal.valueOf(2)) > 0)
            throw new IllegalQuantity("Too much bales!", dto.getNumberOfBales(), BigDecimal.valueOf(0), BigDecimal.valueOf(2));

        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Bed bed = new Bed();
            bed.setBedType(dto.getBedType());
            bed.setNumberOfBales(dto.getNumberOfBales());

            session.persist(bed);
            transaction.commit();
        }
    }

    public static void createBedHorse(BedDto bedDto, HorseDto horseDto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Bed bed = new Bed();
            bed.setBedType(bedDto.getBedType());
            bed.setNumberOfBales(bedDto.getNumberOfBales());

            Horse horse = new Horse();
            horse.setName(horseDto.getName());

            horse.setBed(bed);
            bed.setHorses(new HashSet<>());
            bed.getHorses().add(horse);

            session.persist(bed);
            session.persist(horse);

            transaction.commit();
        }
    }

    public static List<BedDto> getBeds() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.BedDto(b.id, b.bedType, b.numberOfBales)" +
                            " FROM Bed b", BedDto.class)
                    .getResultList();
        }
    }

    public static BedDto getBed(int id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.BedDto(b.id, b.bedType, b.numberOfBales) " +
                            "FROM Bed b WHERE b.id = :id", BedDto.class)
                    .setParameter("id", id)
                    .getSingleResult();
        }
    }

    public static BedHorsesDto getBedWithHorsesFetch(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Bed bed = session.createQuery(
                            "SELECT b FROM Bed b " +
                                    "JOIN FETCH b.horses " +
                                    "WHERE b.id = :id",
                            Bed.class)
                    .setParameter("id", id)
                    .getSingleResultOrNull();

            if (bed == null) {
                return null;
            }

            Set<HorseDto> horseDtos = bed.getHorses()
                    .stream()
                    .map(horse -> new HorseDto(horse.getId(), horse.getName()))
                    .collect(Collectors.toSet());

            return new BedHorsesDto(bed.getId(), bed.getBedType(), bed.getNumberOfBales(), horseDtos);
        }
    }

    public static void updateBed(long id, BedDto dto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Bed bed = session.find(Bed.class, id);
            bed.setBedType(dto.getBedType());
            bed.setNumberOfBales(dto.getNumberOfBales());

            session.persist(bed);
            transaction.commit();
        }
    }

    public static void deleteBed(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            Bed bed = session.find(Bed.class, id);
            session.remove(bed);
            transaction.commit();
        }
    }
}
