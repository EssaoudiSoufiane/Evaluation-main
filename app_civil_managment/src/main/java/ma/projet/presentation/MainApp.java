package ma.projet.presentation;

import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.services.HommeService;
import ma.projet.services.MariageService;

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
            Scanner scanner = new Scanner(new File("src/main/java/ma/projet/presentation/config.txt"));
            String serviceClassName = scanner.nextLine();
            scanner.close();

            // Instanciation dynamique du service
            Class<?> serviceClass = Class.forName(serviceClassName);
            Object service = serviceClass.getDeclaredConstructor().newInstance();

            // Récupération des mariages de l’homme SAFI SAID (id = 1)
            Method method = serviceClass.getMethod("getMariagesByHomme", Long.class);
            List<Mariage> mariages = (List<Mariage>) method.invoke(service, 1L);

            // Récupération de l’homme
            HommeService hommeService = new HommeService();
            Homme homme = hommeService.findById(1L);

            // Format de date
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.FRENCH);

            // Affichage
            System.out.println("Nom : " + homme.getNom() + " " + homme.getPrenom());
            System.out.println("Mariages En Cours :");
            int i = 1;
            for (Mariage m : mariages) {
                if (m.getDateFin() == null) {
                    System.out.printf("%d. Femme : %-15s Date Début : %-15s Nbr Enfants : %d%n",
                            i++,
                            m.getFemme().getNom() + " " + m.getFemme().getPrenom(),
                            sdf.format(m.getDateDebut()),
                            m.getNbrEnfant());
                }
            }

            System.out.println("\nMariages échoués :");
            i = 1;
            for (Mariage m : mariages) {
                if (m.getDateFin() != null) {
                    System.out.printf("%d. Femme : %-15s Date Début : %-15s%n", i++,
                            m.getFemme().getNom() + " " + m.getFemme().getPrenom(),
                            sdf.format(m.getDateDebut()));
                    System.out.printf("   Date Fin : %-15s Nbr Enfants : %d%n",
                            sdf.format(m.getDateFin()), m.getNbrEnfant());
                }
            }

        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
