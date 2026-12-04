package tn.esprit.main;

import tn.esprit.entities.Employe;
import tn.esprit.services.SocieteArrayList;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        SocieteArrayList societe = new SocieteArrayList();

        Employe e1 = new Employe(3, "Ben Ali", "Ahmed", "Informatique", 2);
        Employe e2 = new Employe(1, "Trabelsi", "Sarra", "RH", 3);
        Employe e3 = new Employe(5, "Gharbi", "Mohamed", "Informatique", 1);
        Employe e4 = new Employe(2, "Jaziri", "Ines", "Finance", 2);
        Employe e5 = new Employe(4, "Amri", "Youssef", "Informatique", 1);

        // ---- Ajout ----
        societe.ajouterEmploye(e1);
        societe.ajouterEmploye(e2);
        societe.ajouterEmploye(e3);
        societe.ajouterEmploye(e4);
        societe.ajouterEmploye(e5);

        System.out.println("===== Liste initiale =====");
        societe.displayEmploye();

        // ---- Recherche ----
        System.out.println("\n===== Recherche =====");
        System.out.println("Recherche par nom 'Gharbi' : " + societe.rechercherEmploye("Gharbi"));
        System.out.println("Recherche par nom 'Inconnu' : " + societe.rechercherEmploye("Inconnu"));
        System.out.println("Recherche de e2 : " + societe.rechercherEmploye(e2));
        System.out.println("Recherche d'un employé égal à e4 (même id et nom) : "
                + societe.rechercherEmploye(new Employe(2, "Jaziri", "X", "Y", 0)));

        // ---- Tri naturel (Comparable : par id) ----
        System.out.println("\n===== Tri naturel (par id) =====");
        societe.trierEmployeParId();
        societe.displayEmploye();

        // ---- Tri personnalisé (Comparator : département, grade, nom) ----
        System.out.println("\n===== Tri par département, puis grade, puis nom =====");
        societe.trierEmployeParNomDépartementEtGrade();
        societe.displayEmploye();

        // ---- Recherche avancée ----
        System.out.println("\n===== Employés du département Informatique =====");
        List<Employe> info = societe.rechercherParDepartement("Informatique");
        for (Employe e : info) {
            System.out.println(e);
        }

        // ---- Suppression ----
        System.out.println("\n===== Suppression de e3 =====");
        societe.supprimerEmploye(e3);
        societe.displayEmploye();
    }
}
