package ma.projet.presentation;

import ma.projet.classes.Commande;
import ma.projet.classes.Produit;
import ma.projet.dao.IDao;

import java.io.File;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(new File("src/main/java/ma/projet/presentation/config.txt"));
        String serviceClassName = scanner.nextLine();

        Class<?> serviceClass = Class.forName(serviceClassName);
        Object service = serviceClass.getDeclaredConstructor().newInstance();

        Method produitsParCommandeMethod = serviceClass.getMethod("findProduitsParCommande", int.class);
        List<Object[]> produits = (List<Object[]>) produitsParCommandeMethod.invoke(service, 4);

        Method getCommandeMethod = serviceClass.getMethod("getCommandeById", int.class);
        Commande commande = (Commande) getCommandeMethod.invoke(service, 4);

        SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM yyyy", Locale.FRENCH);
        String dateStr = sdf.format(commande.getDate());

        System.out.println("Commande : " + commande.getId() + "     Date : " + dateStr);
        System.out.println("Liste des produits :");
        System.out.println("Référence   Prix    Quantité");
        for (Object[] row : produits) {
            System.out.println(row[0] + "        " + row[1] + " DH  " + row[2]);
        }

        /* Method produitsPrixMinMethod = serviceClass.getMethod("findByPrixMin", float.class);
        List<Produit> produitsMin = (List<Produit>) produitsPrixMinMethod.invoke(service, 100f);

        System.out.println("Produits dont le prix est supérieur à 100 DH :");
        System.out.println("Référence   Prix");
        for (Produit p : produitsMin) {
            System.out.println(p.getReference() + "        " + p.getPrix() + " DH");
        }*/

        scanner.close();
    }
}
