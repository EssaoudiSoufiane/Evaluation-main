package org.example.services;

import org.example.classes.Tache;
import org.example.util.HibernateUtil;
import org.hibernate.Session;

import java.util.Date;
import java.util.List;

public class TacheService {

    // Méthode 1 : Tâches dont le coût est supérieur à 1000 DH
    public List<Tache> getTachesCouteuses() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Tache> taches = session.createQuery(
                        "FROM Tache t WHERE t.coutHoraire > 1000", Tache.class)
                .list();
        session.close();
        return taches;
    }

    // Méthode 2 : Tâches réalisées entre deux dates (via EmployeTache)
    public List<Tache> getTachesRealiseesEntre(Date debut, Date fin) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Tache> taches = session.createQuery(
                        "SELECT DISTINCT et.tache FROM org.example.classes.EmployeTache et " +
                                "WHERE et.dateDebutReelle >= :debut AND et.dateFinReelle <= :fin", Tache.class)
                .setParameter("debut", debut)
                .setParameter("fin", fin)
                .list();
        session.close();
        return taches;
    }
}
