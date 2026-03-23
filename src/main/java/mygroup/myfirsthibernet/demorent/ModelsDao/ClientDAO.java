package mygroup.myfirsthibernet.demorent.ModelsDao;
import mygroup.myfirsthibernet.demorent.Utils.HibernateUtil;
import mygroup.myfirsthibernet.demorent.Models.*;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.List;

public class ClientDAO
{
    public void save(Client client)
    {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            transaction = session.beginTransaction();
            session.persist(client);
            transaction.commit();
        }
        catch (Exception e)
        {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public void update(Client client)
    {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            transaction = session.beginTransaction();
            session.merge(client);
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
            Client client = session.find(Client.class, id);
            if (client != null) session.remove(client);
            transaction.commit();
        }
        catch (Exception e)
        {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public Client getById(Long id)
    {
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            return session.find(Client.class, id);
        }
        catch (Exception e)
        {
            e.printStackTrace();
            return null;
        }
    }

    public List<Client> getAll()
    {
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            return session.createQuery("FROM Client", Client.class).getResultList();
        }
        catch (Exception e)
        {
            e.printStackTrace();
            return List.of();
        }
    }

    public List<Client> search(String fullName, String phone, String roomsStr, String district, String priceStr)
    {
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {

            StringBuilder hql = new StringBuilder("FROM Client WHERE 1=1");

            if (notEmpty(fullName))  hql.append(" AND LOWER(fullName) LIKE :fullName");
            if (notEmpty(phone))     hql.append(" AND LOWER(phone) LIKE :phone");
            if (notEmpty(roomsStr))  hql.append(" AND desiredRooms = :rooms");
            if (notEmpty(district))  hql.append(" AND LOWER(desiredDistrict) LIKE :district");
            if (notEmpty(priceStr))  hql.append(" AND desiredPrice <= :price");

            Query<Client> query = session.createQuery(hql.toString(), Client.class);

            if (notEmpty(fullName))  query.setParameter("fullName", like(fullName));
            if (notEmpty(phone))     query.setParameter("phone",    like(phone));
            if (notEmpty(roomsStr))  query.setParameter("rooms",    Integer.parseInt(roomsStr.trim()));
            if (notEmpty(district))  query.setParameter("district", like(district));
            if (notEmpty(priceStr))  query.setParameter("price",    Double.parseDouble(priceStr.trim()));

            return query.getResultList();

        } catch (Exception e)
        {
            e.printStackTrace();
            return List.of();
        }
    }

    public List<Client> rentedWithinLastMonth()
    {
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            String hql = "SELECT DISTINCT r.client FROM Rental r " +
                    "WHERE r.startDate >= :monthAgo AND r.startDate <= :today";
            return session.createQuery(hql, Client.class)
                    .setParameter("monthAgo", LocalDate.now().minusMonths(1))
                    .setParameter("today", LocalDate.now())
                    .getResultList();
        }
        catch (Exception e)
        {
            e.printStackTrace();
            return List.of();
        }
    }

    public List<Client> expiringWithinMonth()
    {
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            String hql = "SELECT DISTINCT r.client FROM Rental r " +
                    "WHERE r.endDate >= :today AND r.endDate <= :monthLater";
            return session.createQuery(hql, Client.class)
                    .setParameter("today", LocalDate.now())
                    .setParameter("monthLater", LocalDate.now().plusMonths(1))
                    .getResultList();
        }
        catch (Exception e)
        {
            e.printStackTrace();
            return List.of();
        }
    }

    public List<Client> avgRentalLessThanMonth()
    {
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            String hql = "SELECT r.client FROM Rental r " +
                    "GROUP BY r.client " +
                    "HAVING AVG(r.endDate - r.startDate) < 30";
            return session.createQuery(hql, Client.class)
                    .getResultList();
        }
        catch (Exception e)
        {
            e.printStackTrace();
            return List.of();
        }
    }

    public List<Client> avgRentalMoreThanYear()
    {
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            String hql = "SELECT r.client FROM Rental r " +
                    "GROUP BY r.client " +
                    "HAVING AVG(r.endDate - r.startDate) > 365";
            return session.createQuery(hql, Client.class)
                    .getResultList();
        } catch (Exception e)
        {
            e.printStackTrace();
            return List.of();
        }
    }

    private boolean notEmpty(String s)
    {
        return s != null && !s.trim().isEmpty();
    }

    private String like(String s)
    {
        return "%" + s.trim().toLowerCase() + "%";
    }
}