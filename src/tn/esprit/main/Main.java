package tn.esprit.main;

import tn.esprit.entities.Departement;
import tn.esprit.entities.Employe;
import tn.esprit.services.AffectationHashMap;

import java.util.Map;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {

        AffectationHashMap gestion = new AffectationHashMap();

        Departement info = new Departement(1, "Informatique", 25);
        Departement rh = new Departement(2, "RH", 8);
        Departement finance = new Departement(3, "Finance", 12);

        Employe e1 = new Employe(4, "Ben Ali", "Ahmed", "Informatique", 2);
        Employe e2 = new Employe(1, "Trabelsi", "Sarra", "RH", 3);
        Employe e3 = new Employe(3, "Gharbi", "Mohamed", "Informatique", 1);
        Employe e4 = new Employe(2, "Jaziri", "Ines", "Finance", 2);

        // ---- 3.b Insertion de plusieurs couples Employe-Departement ----
        gestion.ajouterEmployeDepartement(e1, info);
        gestion.ajouterEmployeDepartement(e2, rh);
        gestion.ajouterEmployeDepartement(e3, info);
        gestion.ajouterEmployeDepartement(e4, finance);

        System.out.println("===== 3.b Employés et départements =====");
        gestion.afficherEmployesEtDepartements();

        // ---- 3.c Même employé dans deux départements distincts ----
        System.out.println("\n===== 3.c Ajout de e1 dans un 2e département (RH) =====");
        gestion.ajouterEmployeDepartement(e1, rh);
        gestion.afficherEmployesEtDepartements();
        /*
         * Constat : e1 n'apparaît qu'UNE seule fois, et maintenant avec RH.
         * Dans une Map, la clé est unique : put() avec une clé déjà présente
         * ne crée pas de doublon, il REMPLACE l'ancienne valeur (Informatique).
         * La structure garantit donc qu'un employé n'a qu'un seul département.
         * (Cela marche parce que Employe redéfinit equals() et hashCode().)
         */

        // ---- 6. Liste des employés ----
        System.out.println("\n===== 6. Employés =====");
        gestion.afficherEmployes();

        // ---- 7. Liste des départements ----
        System.out.println("\n===== 7. Départements =====");
        gestion.afficherDepartements();

        // ---- 8. Recherche d'un employé ----
        System.out.println("\n===== 8. Recherche employé =====");
        System.out.println("e3 existe ? " + gestion.rechercherEmploye(e3));
        System.out.println("Employé (99, Inconnu) existe ? "
                + gestion.rechercherEmploye(new Employe(99, "Inconnu", "X", "Y", 0)));

        // ---- 9. Recherche d'un département ----
        System.out.println("\n===== 9. Recherche département =====");
        System.out.println("Finance existe ? " + gestion.rechercherDepartement(finance));
        System.out.println("Marketing existe ? "
                + gestion.rechercherDepartement(new Departement(9, "Marketing", 5)));

        // ---- 10. Tri par identifiant (TreeMap) ----
        System.out.println("\n===== 10. Tri des employés par id (TreeMap) =====");
        TreeMap<Employe, Departement> triee = gestion.trierMap();
        for (Map.Entry<Employe, Departement> entry : triee.entrySet()) {
            System.out.println(entry.getKey() + " ---> " + entry.getValue());
        }

        // ---- 5. Suppression d'une affectation précise ----
        System.out.println("\n===== 5. supprimerEmployeEtDepartement(e4, info) : mauvaise affectation =====");
        gestion.supprimerEmployeEtDepartement(e4, info);   // e4 est dans Finance -> rien n'est supprimé
        gestion.afficherEmployesEtDepartements();

        System.out.println("\n===== 5. supprimerEmployeEtDepartement(e4, finance) =====");
        gestion.supprimerEmployeEtDepartement(e4, finance); // affectation exacte -> supprimée
        gestion.afficherEmployesEtDepartements();

        // ---- 4. Suppression d'un employé ----
        System.out.println("\n===== 4. supprimerEmploye(e2) =====");
        gestion.supprimerEmploye(e2);
        gestion.afficherEmployesEtDepartements();
    }
}
