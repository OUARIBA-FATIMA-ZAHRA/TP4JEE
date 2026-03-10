package ma.fatima.services;

import ma.fatima.dao.IDao;
import ma.fatima.entities.Salle;
import org.hibernate.Session;
import org.hibernate.Transaction;
import ma.fatima.util.HibernateUtil;

import java.util.List;

public class SalleService implements IDao<Salle> {

    public boolean create(Salle o) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(o);

        tx.commit();
        session.close();

        return true;
    }

    public boolean delete(Salle o) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.delete(o);

        tx.commit();
        session.close();

        return true;
    }

    public boolean update(Salle o) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.update(o);

        tx.commit();
        session.close();

        return true;
    }

    public Salle findById(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Salle salle = session.get(Salle.class, id);

        session.close();

        return salle;
    }

    public List<Salle> findAll() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Salle> salles = session.createQuery("from Salle", Salle.class).list();

        session.close();

        return salles;
    }
}