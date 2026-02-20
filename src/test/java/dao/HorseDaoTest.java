package dao;

import configuration.SessionFactoryUtil;
import dto.HorseDto;
import entity.Horse;
import jakarta.validation.ConstraintViolationException;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class HorseDaoTest {
    private static SessionFactory sessionFactory = new SessionFactoryUtil().getSessionFactory();

    @BeforeAll
    static void setup() {
        sessionFactory = SessionFactoryUtil.getSessionFactory();
    }

    @AfterAll
    static void close() {
        sessionFactory.close();
    }

    @BeforeEach
    void initTests() {
        sessionFactory.getSchemaManager().truncateMappedObjects();
    }

    @AfterEach
    void endTests() {
        sessionFactory.getSchemaManager().truncateMappedObjects();
    }

    @Test
    public void givenHorse_whenSave_thanGetOk() {
        HorseDto horse = HorseDto.builder()
                .name("Name")
                .build();

        HorseDao.createHorse(horse);

        List<HorseDto> horses = HorseDao.getHorses();
        assertEquals(1, horses.getFirst().getId());
        assertEquals("Name", horses.getFirst().getName());
    }

    @Test
    public void whenNameStartsWithSmallLetter_thenConstraintViolationEx() {
        HorseDto horse = HorseDto.builder()
                .name("name")
                .build();

        assertThrows(ConstraintViolationException.class, () -> HorseDao.createHorse(horse));
    }
}
