package ma.fatima.services;


import ma.fatima.dao.IDao;
import ma.fatima.entities.Machine;
import org.hibernate.Session;
import org.hibernate.Transaction;
import ma.fatima.util.HibernateUtil;

import java.util.Date;
import java.util.List;

public class MachineService implements IDao<Machine> {

    public boolean create(Machine o) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(o);

        tx.commit();
        session.close();

        return true;
    }

    public boolean delete(Machine o) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.delete(o);

        tx.commit();
        session.close();

        return true;
    }

    public boolean update(Machine o) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.update(o);

        tx.commit();
        session.close();

        return true;
    }

    public Machine findById(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Machine machine = session.get(Machine.class, id);

        session.close();

        return machine;
    }

    public List<Machine> findAll() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Machine> machines = session.createQuery("from Machine", Machine.class).list();

        session.close();

        return machines;
    }

    public List<Machine> findBetweenDate(Date d1, Date d2) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Machine> machines = session
                .getNamedQuery("findBetweenDate")
                .setParameter("d1", d1)
                .setParameter("d2", d2)
                .list();

        session.close();

        return machines;
    }
}