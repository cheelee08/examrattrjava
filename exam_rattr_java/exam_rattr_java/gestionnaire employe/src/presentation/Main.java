package presentation;

import service.EmployeService;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeService service = new EmployeService();

        int choix;

        do {
            System.out.println("\n===== GESTION DES EMPLOYÉS =====");
            System.out.println("1. Ajouter un employé");
            System.out.println("2. Afficher tous les employés");
            System.out.println("3. Rechercher un employé");
            System.out.println("4. Statistiques");
            System.out.println("5. Quitter");
            System.out.print("Votre choix : ");

            choix = sc.nextInt();
            sc.nextLine(); // vider buffer

            switch (choix) {

                case 1:
                    System.out.println("=== Ajout ===");

                    System.out.print("Matricule : ");
                    String m = sc.nextLine();

                    System.out.print("Nom : ");
                    String n = sc.nextLine();

                    System.out.print("Prénom : ");
                    String p = sc.nextLine();

                    System.out.print("Département : ");
                    String d = sc.nextLine();

                    System.out.print("Salaire brut : ");
                    double s = sc.nextDouble();
                    sc.nextLine();

                    service.inscrireEmploye(m, n, p, d, s);
                    break;

                case 2:
                    service.afficherTousLesEmployes();
                    break;

                case 3:
                    System.out.print("Matricule : ");
                    String rech = sc.nextLine();
                    service.rechercherEtAfficher(rech);
                    break;

                case 4:
                    service.afficherStatistiques();
                    break;

                case 5:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println(" Choix invalide.");
            }

        } while (choix != 5);

        sc.close();
    }
}