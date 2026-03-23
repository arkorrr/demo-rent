package mygroup.myfirsthibernet.demorent.ModelsDao;
import mygroup.myfirsthibernet.demorent.Utils.HibernateUtil;
import mygroup.myfirsthibernet.demorent.Models.*;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class LandlordDAO
{
    public void save(Landlord landlord)
    {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            transaction = session.beginTransaction();
            session.persist(landlord);
            transaction.commit();
        }
        catch (Exception e)
        {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public void update(Landlord landlord)
    {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            transaction = session.beginTransaction();
            session.merge(landlord);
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
            Landlord landlord = session.find(Landlord.class, id);
            if (landlord != null) session.remove(landlord);
            transaction.commit();
        }
        catch (Exception e)
        {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public Landlord getById(Long id)
    {
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            return session.find(Landlord.class, id);
        }
        catch (Exception e)
        {
            e.printStackTrace();
            return null;
        }
    }

    public List<Landlord> getAll()
    {
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            return session.createQuery(
                    "SELECT DISTINCT l FROM Landlord l LEFT JOIN FETCH l.apartments",
                    Landlord.class
            ).getResultList();
        }
        catch (Exception e)
        {
            e.printStackTrace();
            return List.of();
        }
    }
}