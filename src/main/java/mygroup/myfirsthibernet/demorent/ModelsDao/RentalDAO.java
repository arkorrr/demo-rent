package mygroup.myfirsthibernet.demorent.ModelsDao;
import mygroup.myfirsthibernet.demorent.Utils.HibernateUtil;
import mygroup.myfirsthibernet.demorent.Models.*;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class RentalDAO
{
    public void save(Rental rental)
    {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            transaction = session.beginTransaction();
            session.persist(rental);
            transaction.commit();
        }
        catch (Exception e)
        {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public void update(Rental rental)
    {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            transaction = session.beginTransaction();
            session.merge(rental);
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
            Rental rental = session.find(Rental.class, id);
            if (rental != null) session.remove(rental);
            transaction.commit();
        }
        catch (Exception e)
        {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public Rental getById(Long id)
    {
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            return session.find(Rental.class, id);
        }
        catch (Exception e)
        {
            e.printStackTrace();
            return null;
        }
    }

    public List<Rental> getAll()
    {
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            return session.createQuery(
                    "SELECT DISTINCT r FROM Rental r " +
                            "LEFT JOIN FETCH r.client " +
                            "LEFT JOIN FETCH r.apartment",
                    Rental.class
            ).getResultList();
        }
        catch (Exception e)
        {
            e.printStackTrace();
            return List.of();
        }
    }

    public Double getAvgPrice() {
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            Double result = session.createQuery(
                            "SELECT AVG(r.apartment.price) FROM Rental r", Double.class)
                    .uniqueResult();
            return result != null ? result : 0.0;
        }
        catch (Exception e)
        {
            e.printStackTrace();
            return 0.0;
        }
    }

    public Double getMaxPrice()
    {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Double result = session.createQuery(
                            "SELECT MAX(r.apartment.price) FROM Rental r", Double.class)
                    .uniqueResult();
            return result != null ? result : 0.0;
        }
        catch (Exception e)
        {
            e.printStackTrace();
            return 0.0;
        }
    }

    public Double getMinPrice()
    {
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            Double result = session.createQuery(
                            "SELECT MIN(r.apartment.price) FROM Rental r", Double.class)
                    .uniqueResult();
            return result != null ? result : 0.0;
        }
        catch (Exception e)
        {
            e.printStackTrace();
            return 0.0;
        }
    }
}