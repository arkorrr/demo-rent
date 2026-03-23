package mygroup.myfirsthibernet.demorent.ModelsDao;
import mygroup.myfirsthibernet.demorent.Utils.HibernateUtil;
import mygroup.myfirsthibernet.demorent.Models.*;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class ApartmentDAO
{

    public void save(Apartment apartment)
    {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            transaction = session.beginTransaction();
            session.persist(apartment);
            transaction.commit();
        }
        catch (Exception e)
        {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public void update(Apartment apartment)
    {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            transaction = session.beginTransaction();
            session.merge(apartment);
            transaction.commit();
        }
        catch (Exception e)
        {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public void delete(Long id)
    {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            transaction = session.beginTransaction();
            Apartment apartment = session.find(Apartment.class, id);
            if (apartment != null) session.remove(apartment);
            transaction.commit();
        }
        catch (Exception e)
        {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public Apartment getById(Long id)
    {
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            return session.find(Apartment.class, id);
        }
        catch (Exception e)
        {
            e.printStackTrace();
            return null;
        }
    }

    public List<Apartment> getAll()
    {
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            return session.createQuery("FROM Apartment", Apartment.class).getResultList();
        }
        catch (Exception e)
        {
            e.printStackTrace();
            return List.of();
        }
    }
}