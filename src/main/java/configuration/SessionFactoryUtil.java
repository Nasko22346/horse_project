package configuration;
import entity.*;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

public class SessionFactoryUtil {
    private static SessionFactory sessionFactory;

    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            Configuration configuration = new Configuration();
            configuration.addAnnotatedClass(Blacksmith.class);
            configuration.addAnnotatedClass(FeedingHasHorse.class);
            configuration.addAnnotatedClass(Activity.class);
            configuration.addAnnotatedClass(Bed.class);
            configuration.addAnnotatedClass(Box.class);
            configuration.addAnnotatedClass(Doctor.class);
            configuration.addAnnotatedClass(Feeding.class);
            configuration.addAnnotatedClass(Horse.class);
            configuration.addAnnotatedClass(Procedure.class);
            configuration.addAnnotatedClass(Rider.class);
            configuration.addAnnotatedClass(Trainer.class);
            configuration.addAnnotatedClass(HorseHasActivity.class);
            configuration.addAnnotatedClass(IsHorseShod.class);
            configuration.addAnnotatedClass(HorseProcedure.class);
            configuration.addAnnotatedClass(LivingBeing.class);

            ServiceRegistry serviceRegistry
                    = new StandardServiceRegistryBuilder()
                    .applySettings(configuration.getProperties()).build();
            sessionFactory = configuration.buildSessionFactory(serviceRegistry);
        }
        return sessionFactory;
    }
}
