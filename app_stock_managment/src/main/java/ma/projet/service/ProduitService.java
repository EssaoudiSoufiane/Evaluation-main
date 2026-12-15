package ma.projet.service;

import ma.projet.classes.Commande;
import ma.projet.classes.Produit;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class ProduitService implements IDao<Produit> {
    public void create(Produit p) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        s.beginTransaction();
        s.persist(p);
        s.getTransaction().commit();
        s.close();
    }

    public Produit findById(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Produit p = s.get(Produit.class, id);
        s.close();
        return p;
    }

    public List<Produit> findAll() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Produit> produits = s.createQuery("from Produit", Produit.class).list();
        s.close();
        return produits;
    }

    public List<Object[]> findProduitsParCommande(int idCommande) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Object[]> result = s.createQuery(
                        "select lc.produit.reference, lc.prix, lc.quantite from LigneCommandeProduit lc " +
                                "where lc.commande.id = :id")
                .setParameter("id", idCommande)
                .list();
        s.close();
        return result;
    }

    public Commande getCommandeById(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Commande c = s.get(Commande.class, id);
        s.close();
        return c;
    }

    public List<Produit> findByPrixMin(float min) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Produit> produits = s.createNamedQuery("Produit.findByPrixMin", Produit.class)
                .setParameter("min", min)
                .list();
        s.close();
        return produits;
    }

}
