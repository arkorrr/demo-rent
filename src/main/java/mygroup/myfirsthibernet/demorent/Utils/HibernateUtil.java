package mygroup.myfirsthibernet.demorent.Utils;

import mygroup.myfirsthibernet.demorent.Models.*;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

public class HibernateUtil
{
    private static SessionFactory sessionFactory;

    public HibernateUtil()
    {

    }
    public static SessionFactory getSessionFactory()
    {
        if (sessionFactory == null)
        {
            try
            {
                Configuration configuration = new Configuration().configure("hibernate.cfg.xml");
                configuration.addAnnotatedClass(Apartment.class);
                configuration.addAnnotatedClass(Client.class);
                configuration.addAnnotatedClass(Rental.class);
                configuration.addAnnotatedClass(Landlord.class);

                ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder()
                        .applySettings(configuration.getProperties()).build();
                System.out.println("Hibernate Java Config serviceRegistry created");
                sessionFactory = configuration.buildSessionFactory(serviceRegistry);
                return sessionFactory;

            } catch (Exception e)
            {
                e.printStackTrace();
            }
        }
        return sessionFactory;
    }
}