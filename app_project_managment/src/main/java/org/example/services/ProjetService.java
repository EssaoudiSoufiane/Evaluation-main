package org.example.services;

import org.example.classes.Projet;
import org.example.classes.Tache;
import org.example.dao.IDao;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class ProjetService implements IDao<Projet> {

    @Override
    public void create(Projet p) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.persist(p);
        tx.commit();
        session.close();
    }

    @Override
    public Projet findById(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Projet projet = session.get(Projet.class, id);
        session.close();
        return projet;
    }

    @Override
    public List<Projet> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Projet> projets = session.createQuery("from Projet", Projet.class).list();
        session.close();
        return projets;
    }

    public List<Tache> getTachesPlanifiees(Long projetId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Tache> taches = session.createQuery(
                        "from Tache t where t.projet.id = :id", Tache.class)
                .setParameter("id", projetId)
                .list();
        session.close();
        return taches;
    }

    public List<Object[]> getTachesRealisees(Long projetId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Object[]> result = session.createQuery(
                        "select t.id, t.nom, et.dateDebutReelle, et.dateFinReelle " +
                                "from EmployeTache et join et.tache t " +
                                "where t.projet.id = :id", Object[].class)
                .setParameter("id", projetId)
                .list();
        session.close();
        return result;
    }
}
