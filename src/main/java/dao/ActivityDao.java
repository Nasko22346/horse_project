package dao;

import configuration.SessionFactoryUtil;
import dto.*;
import entity.*;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.HashSet;
import java.util.List;

public class ActivityDao {
    public static void createActivity(ActivityDto dto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Activity activity = new Activity();
            activity.setActivityType(dto.getActivityType());

            session.persist(activity);
            transaction.commit();
        }
    }

    public static void createActivityHorseHasActivity(ActivityDto activityDto, HorseHasActivityDto horseHasActivityDto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Activity activity = new Activity();
            activity.setActivityType(activityDto.getActivityType());

            HorseHasActivity horseHasActivity = new HorseHasActivity();
            horseHasActivity.setBeginsIn(horseHasActivityDto.getBeginsIn());
            horseHasActivity.setEndsIn(horseHasActivityDto.getEndsIn());

            horseHasActivity.setActivity(activity);

            activity.setHorseHasActivities(new HashSet<>());
            activity.getHorseHasActivities().add(horseHasActivity);

            session.persist(activity);
            session.persist(activity);

            transaction.commit();
        }
    }

    public static List<ActivityDto> getActivities() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.ActivityDto(a.id, a.activityType)" +
                            " FROM Activity a", ActivityDto.class)
                    .getResultList();
        }
    }

    public static ActivityDto getActivity(int id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.ActivityDto(a.id, a.activityType) " +
                            "FROM Activity a WHERE a.id = :id", ActivityDto.class)
                    .setParameter("id", id)
                    .getSingleResult();
        }
    }

    public static void updateActivity(long id, ActivityDto dto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Activity activity = session.find(Activity.class, id);
            activity.setActivityType(dto.getActivityType());

            session.persist(activity);
            transaction.commit();
        }
    }

    public static void deleteActivity(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            Activity activity = session.find(Activity.class, id);
            session.remove(activity);
            transaction.commit();
        }
    }
}
