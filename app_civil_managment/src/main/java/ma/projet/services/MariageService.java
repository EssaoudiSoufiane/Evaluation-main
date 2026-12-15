package ma.projet.services;

import ma.projet.beans.Mariage;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class MariageService implements IDao<Mariage> {

    @Override
    public void create(Mariage m) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        s.beginTransaction();
        s.persist(m);
        s.getTransaction().commit();
        s.close();
    }

    @Override
    public Mariage findById(Long id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Mariage m = s.get(Mariage.class, id);
        s.close();
        return m;
    }

    @Override
    public List<Mariage> findAll() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Mariage> list = s.createQuery("from Mariage", Mariage.class).list();
        s.close();
        return list;
    }

    @Override
    public void update(Mariage m) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        s.beginTransaction();
        s.merge(m);
        s.getTransaction().commit();
        s.close();
    }

    @Override
    public void delete(Mariage m) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        s.beginTransaction();
        s.remove(m);
        s.getTransaction().commit();
        s.close();
    }

    // 🔍 Mariages d’un homme donné
    public List<Mariage> getMariagesByHomme(Long hommeId) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Mariage> mariages = s.createQuery(
                        "FROM Mariage m WHERE m.homme.id = :id", Mariage.class)
                .setParameter("id", hommeId)
                .list();
        s.close();
        return mariages;
    }
}
