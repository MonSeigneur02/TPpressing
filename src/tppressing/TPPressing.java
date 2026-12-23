/*TRAMIER Jules
 * BARBARO PAUl
 * Groupe CA
 *17/11/2026
 *TP Pressing
 */
package tppressing;

import java.io.IOException;
import java.util.Scanner;
import java.time.LocalDate;


/**
 *
 * @author jules
 */
public class TPPressing {

    /**
     * @param args the command line arguments
     */
   
    public static void main(String[] args) throws IOException {

        // Tarifs : lignes = lavage, séchage, détachage, repassage ; colonnes = A, B, C
        double[][] tarifs = {
            {8, 12, 14},
            {4, 4.2, 4.4},
            {3, 4.5, 5.25},
            {5, 5, 8}
        };

        Etablissement e = new Etablissement("Pressing EPF", tarifs);

        // Test des clients (ajoutés dans le désordre pour vérifier le tri)
        e.ajouter("Paul", "0535145103");
        e.ajouter("Jules", "0102245520", "jules@mail.fr");
        e.ajouter("Alice", "0611111111");
        e.ajouter("Paul", "0535145103");                 // doublon : ignoré
        Client paul = e.rechercher("Paul", "0535145103");
        System.out.println("Recherche Paul : " + paul);
        System.out.println("Recherche Zoe : " + e.rechercher("Zoe", "000"));   // null attendu

        // Test des dépôts (prix attendus entre parenthèses)
        System.out.println("Express A sans repassage : " + e.ajouter(paul, 'A', false));  // 12.0
        System.out.println("Express A avec repassage : " + e.ajouter(paul, 'A', true));   // 17.0
        System.out.println("Standard B : " + e.ajouter(paul, 'B'));                       // 25.7
        System.out.println("Intensive A, vin : " + e.ajouter(paul, 'A', 2));              // 8*1.2+4+3*1.2+5 = 22.2

        e.afficher();
         e.versFichierClients();
        e.versFichierDepots();
        e.depuisFichierClients();
        e.depuisFichierDepots();
        
         Scanner sc = new Scanner(System.in);
        System.out.println("Quelles est la date à afficher ? (yyyy-MM-dd)");
        String rep = sc.nextLine();
        LocalDate date = LocalDate.parse(rep);
        e.lister(date);
        
        LocalDate dateDeb, dateFin;
        do {
           
            System.out.println("Quelle est la date de début ? (yyyy-MM-dd)");
            dateDeb = LocalDate.parse(sc.nextLine());
            System.out.println("Quelle est la date de fin ? (yyyy-MM-dd)");
            dateFin = LocalDate.parse(sc.nextLine());
            if (dateDeb.isAfter(dateFin)) {
                System.out.println("Erreur : la date de fin est avant la date de début");
            }
        } while (dateDeb.isAfter(dateFin));

        e.lister("Paul", "0535145103", dateDeb, dateFin);

    }
}
