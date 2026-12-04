package tn.esprit.services;

import tn.esprit.entities.Departement;
import tn.esprit.entities.Employe;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

/**
 * Gestion des affectations Employé -> Département.
 *
 * Choix de la collection : Map<Employe, Departement> (HashMap)
 *  - clé   = Employe      -> une clé est UNIQUE dans une Map, donc un employé
 *                            ne peut être affecté qu'à un seul département ;
 *  - valeur = Departement -> plusieurs employés peuvent partager le même département.
 *  - HashMap : éléments non triés (ordre non garanti), comme demandé.
 *
 * Pré-requis : Employe doit redéfinir equals() ET hashCode() (sinon deux objets
 * "égaux" seraient considérés comme deux clés différentes).
 */
public class AffectationHashMap {

    private Map<Employe, Departement> affectations = new HashMap<>();

    // 2. Affectation d'un employé à un département
    public void ajouterEmployeDepartement(Employe e, Departement d) {
        // put() remplace l'ancienne valeur si la clé existe déjà :
        // l'employé n'est donc jamais dans deux départements en même temps.
        Departement ancien = affectations.put(e, d);
        if (ancien != null && !ancien.equals(d)) {
            System.out.println("Attention : " + e.getNom() + " était affecté à "
                    + ancien.getNomDepartement() + " -> réaffecté à " + d.getNomDepartement());
        }
    }

    // 3.a Affichage des employés et de leurs départements
    public void afficherEmployesEtDepartements() {
        for (Map.Entry<Employe, Departement> entry : affectations.entrySet()) {
            System.out.println(entry.getKey() + " ---> " + entry.getValue());
        }
    }

    // 4. Suppression d'un employé (et donc de son affectation)
    public void supprimerEmploye(Employe e) {
        affectations.remove(e);
    }

    // 5. Suppression d'une affectation précise (seulement si e est bien affecté à d)
    public void supprimerEmployeEtDepartement(Employe e, Departement d) {
        affectations.remove(e, d);
    }

    // 6. Affichage de la liste des employés (les clés)
    public void afficherEmployes() {
        for (Employe e : affectations.keySet()) {
            System.out.println(e);
        }
    }

    // 7. Affichage des départements associés aux employés (les valeurs)
    public void afficherDepartements() {
        for (Departement d : affectations.values()) {
            System.out.println(d);
        }
    }

    // 8. Recherche d'un employé (parmi les clés)
    public boolean rechercherEmploye(Employe e) {
        return affectations.containsKey(e);
    }

    // 9. Recherche d'un département (parmi les valeurs)
    public boolean rechercherDepartement(Departement d) {
        return affectations.containsValue(d);
    }

    // 10. Tri des employés selon leur identifiant
    // TreeMap trie ses clés avec compareTo() de Employe (Comparable -> tri par id)
    public TreeMap<Employe, Departement> trierMap() {
        return new TreeMap<>(affectations);
    }
}
