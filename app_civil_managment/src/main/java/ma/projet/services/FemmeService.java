package ma.projet.services;

import ma.projet.beans.Femme;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class FemmeService implements IDao<Femme> {

    @Override
    public void create(Femme f) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        s.beginTransaction();
        s.persist(f);
        s.getTransaction().commit();
        s.close();
    }

    @Override
    public Femme findById(Long id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Femme f = s.get(Femme.class, id);
        s.close();
        return f;
    }

    @Override
    public List<Femme> findAll() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Femme> list = s.createQuery("from Femme", Femme.class).list();
        s.close();
        return list;
    }

    @Override
    public void update(Femme f) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        s.beginTransaction();
        s.merge(f);
        s.getTransaction().commit();
        s.close();
    }

    @Override
    public void delete(Femme f) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        s.beginTransaction();
        s.remove(f);
        s.getTransaction().commit();
        s.close();
    }

    // 🔢 Nombre d’enfants entre deux dates (requête native)
    public int getNbrEnfantsEntreDates(Long femmeId, Date debut, Date fin) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Object result = s.createNativeQuery(
                        "SELECT SUM(nbr_enfant) FROM mariage WHERE femme_id = :id AND date_debut >= :debut AND (date_fin IS NULL OR date_fin <= :fin)")
                .setParameter("id", femmeId)
                .setParameter("debut", debut)
                .setParameter("fin", fin)
                .getSingleResult();
        s.close();
        return result != null ? ((Number) result).intValue() : 0;
    }

    // 👰 Femmes mariées au moins deux fois (requête nommée)
    public List<Femme> getFemmesMarieesPlusieursFois() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Femme> femmes = s.createQuery(
                "SELECT m.femme FROM Mariage m GROUP BY m.femme HAVING COUNT(m.id) >= 2",
                Femme.class).list();
        s.close();
        return femmes;
    }
}
