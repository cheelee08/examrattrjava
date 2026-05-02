package service;

import model.Employe;
import repository.EmployeRepository;

public class EmployeService {

    private EmployeRepository repository = new EmployeRepository();

    public void inscrireEmploye(String matricule, String nom, String prenom, String departement, double salaireBrut) {

        // VALIDATIONS
        if (matricule == null || matricule.isEmpty()) {
            System.out.println("Matricule obligatoire.");
            return;
        }

        if (repository.rechercherParMatricule(matricule) != null) {
            System.out.println(" Matricule déjà existant.");
            return;
        }

        if (nom.isEmpty() || prenom.isEmpty()) {
            System.out.println(" Nom et prénom obligatoires.");
            return;
        }

        if (salaireBrut <= 0) {
            System.out.println(" Salaire invalide.");
            return;
        }

        Employe e = new Employe(matricule, nom, prenom, departement, salaireBrut);
        repository.ajouter(e);

        System.out.println(" Employé enregistré avec succès.");
    }

    public void afficherTousLesEmployes() {
        Employe[] list = repository.listerTous();

        if (list.length == 0) {
            System.out.println("Aucun employé.");
            return;
        }

        for (Employe e : list) {
            e.afficher();
        }
    }

    public void rechercherEtAfficher(String matricule) {
        Employe e = repository.rechercherParMatricule(matricule);

        if (e == null) {
            System.out.println(" Employé introuvable.");
        } else {
            e.afficher();
        }
    }

    public void afficherStatistiques() {
        Employe[] list = repository.listerTous();

        if (list.length == 0) {
            System.out.println("Aucune donnée.");
            return;
        }

        double totalBrut = 0;
        double totalNet = 0;

        for (Employe e : list) {
            totalBrut += e.getSalaireBrut();
            totalNet += e.calculerSalaireNet();
        }

        System.out.println("===== STATISTIQUES =====");
        System.out.println("Nombre d'employés : " + list.length);
        System.out.println("Salaire brut moyen : " + (totalBrut / list.length));
        System.out.println("Salaire net moyen  : " + (totalNet / list.length));
    }
}