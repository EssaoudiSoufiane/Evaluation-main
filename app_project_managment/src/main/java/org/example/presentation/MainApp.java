package org.example.presentation;

import org.example.classes.Projet;
import java.io.File;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        try {
            // Lecture du nom de la classe service depuis config.txt
            Scanner scanner = new Scanner(new File("src/main/java/org/example/presentation/config.txt"));
            String serviceClassName = scanner.nextLine();
            scanner.close();

            // Instanciation dynamique du service
            Class<?> serviceClass = Class.forName(serviceClassName);
            Object service = serviceClass.getDeclaredConstructor().newInstance();

            // Récupération du projet (via findById)
            Method methodFindProjet = serviceClass.getMethod("findById", Long.class);
            Projet projet = (Projet) methodFindProjet.invoke(service, 4L);

            // Format de date
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM yyyy", Locale.FRENCH);
            String dateDebut = sdf.format(projet.getDateDebut());


            // Appel de la méthode getTachesRealisees(Long projetId)
            Method methodTaches = serviceClass.getMethod("getTachesRealisees", Long.class);
            List<Object[]> taches = (List<Object[]>) methodTaches.invoke(service, projet.getId());

            // Affichage dynamique du projet
            System.out.printf("Projet : %-4d  Nom : %-20s  Date début : %s%n",
                    projet.getId(), projet.getNom(), dateDebut);

            System.out.println("Liste des tâches:");
            System.out.println("Num Nom            Date Début Réelle   Date Fin Réelle");

            for (Object[] row : taches) {
                Long id = (Long) row[0];
                String nom = (String) row[1];
                String debut = sdf.format((java.util.Date) row[2]);
                String fin = sdf.format((java.util.Date) row[3]);

                System.out.printf("%-4d %-15s %-20s %-20s%n", id, nom, debut, fin);
            }

        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
