package org.example.services;

import org.example.classes.Tache;
import org.example.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class EmployeService {
    public List<Tache> getTachesByEmploye(Long employeId) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Tache> taches = s.createQuery(
                        "select et.tache from EmployeTache et where et.employe.id = :id", Tache.class)
                .setParameter("id", employeId)
                .list();
        s.close();
        return taches;
    }
}
