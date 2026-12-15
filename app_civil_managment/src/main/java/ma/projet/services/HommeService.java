package ma.projet.services;

import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.util.Date;
import java.util.List;

public class HommeService implements IDao<Homme> {

    public void create(Homme h) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        s.beginTransaction();
        s.persist(h);
        s.getTransaction().commit();
        s.close();
    }

    public Homme findById(Long id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Homme h = s.get(Homme.class, id);
        s.close();
        return h;
    }

    public List<Homme> findAll() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Homme> list = s.createQuery("from Homme", Homme.class).list();
        s.close();
        return list;
    }

    public void update(Homme h) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        s.beginTransaction();
        s.merge(h);
        s.getTransaction().commit();
        s.close();
    }

    public void delete(Homme h) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        s.beginTransaction();
        s.remove(h);
        s.getTransaction().commit();
        s.close();
    }

    // 🔍 Méthode spécifique : épouses entre deux dates
    public List<Mariage> getEpousesEntreDates(Long hommeId, Date debut, Date fin) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Mariage> mariages = s.createQuery(
                        "FROM Mariage m WHERE m.homme.id = :id AND m.dateDebut >= :debut AND (m.dateFin IS NULL OR m.dateFin <= :fin)",
                        Mariage.class)
                .setParameter("id", hommeId)
                .setParameter("debut", debut)
                .setParameter("fin", fin)
                .list();
        s.close();
        return mariages;
    }
}
