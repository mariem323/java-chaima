package tn.esprit.main;

import tn.esprit.entities.Departement;
import tn.esprit.services.DepartementHashSet;

public class Main {
    public static void main(String[] args) {

        DepartementHashSet gestion = new DepartementHashSet();

        Departement d1 = new Departement(3, "Informatique", 25);
        Departement d2 = new Departement(1, "RH", 8);
        Departement d3 = new Departement(4, "Finance", 12);
        Departement d4 = new Departement(2, "Informatique", 10);
        Departement doublon = new Departement(3, "Informatique", 99); // même id + même nom que d1

        // ---- Ajout ----
        System.out.println("===== Ajout =====");
        gestion.ajouterDepartement(d1);
        gestion.ajouterDepartement(d2);
        gestion.ajouterDepartement(d3);
        gestion.ajouterDepartement(d4);
        gestion.ajouterDepartement(doublon); // refusé grâce à equals() + hashCode()

        // ---- Affichage (HashSet : ordre non garanti) ----
        System.out.println("\n===== Affichage (ordre non garanti) =====");
        gestion.afficherDepartements();

        // ---- Recherche ----
        System.out.println("\n===== Recherche =====");
        System.out.println("Recherche 'RH' : " + gestion.rechercherDepartement("RH"));
        System.out.println("Recherche 'Marketing' : " + gestion.rechercherDepartement("Marketing"));
        System.out.println("Recherche d3 : " + gestion.rechercherDepartement(d3));

        // ---- Tri par id (TreeSet + Comparable) ----
        System.out.println("\n===== Tri par id =====");
        gestion.trierDepartementsParId();

        // ---- Tri par nom puis nombre d'employés (TreeSet + Comparator) ----
        System.out.println("\n===== Tri par nom puis nombre d'employés =====");
        gestion.trierDepartementsParNomEtNombreEmployes();

        // ---- Suppression ----
        System.out.println("\n===== Suppression =====");
        gestion.supprimerDepartement(d2);
        gestion.supprimerDepartement(new Departement(99, "Inexistant", 0));
        gestion.afficherDepartements();
    }
}
