package dao;

import configuration.SessionFactoryUtil;
import entity.BaseEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.function.Consumer;

public class GenericDao<T extends BaseEntity, ID> {
    private final Class<T> baseClass;

    public GenericDao(Class<T> baseClass) {
        this.baseClass = baseClass;
    }

    public void create(T entity) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(entity);
            tx.commit();
        }
    }

    public T findById(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.find(baseClass, id);
        }
    }

    public List<T> findAll() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM " + baseClass.getSimpleName(), baseClass)
                    .getResultList();
        }
    }

    public void update(long id, T updatedEntity) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();

            T existing = session.find(baseClass, id);
            if (existing == null) {
                throw new RuntimeException("Entity not found");
            }

            updatedEntity.setId(id);

            session.merge(updatedEntity);

            tx.commit();
        }
    }

    public void delete(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            T entity = session.find(baseClass, id);
            if (entity != null) {
                session.remove(entity);
            }
            tx.commit();
        }
    }
}
