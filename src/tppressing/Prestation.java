/*TRAMIER Jules
 * BARBARO PAUl
 * Groupe CA
 *17/11/2026
 *TP Pressing
 */
package tppressing;

/**
 *
 * @author jules
 */
public class Prestation {

    private char categorie;   // 'A' (léger), 'B' (moyen) ou 'C' (lourd)

    public Prestation(char categorie) {
        this.categorie = categorie;
    }

    public String toString() {
        return "categorie : " + categorie;
    }

   // Getter : permet aux sous-classes de lire la catégorie (l'attribut est privé)
    public char getCategorie() {
        return categorie;
    }

    // Prix du lavage (ligne 0 du tableau des tarifs)
    // categorie - 'A' donne la colonne : A->0, B->1, C->2
    public double lavage(double[][] tabTarifs) {
        return tabTarifs[0][categorie - 'A'];
    }

    // Prix du séchage (ligne 1)
    public double sechage(double[][] tabTarifs) {
        return tabTarifs[1][categorie - 'A'];
    }

    // Prix du détachage (ligne 2) : pas de détachage dans la prestation de base
    public double detachage(double[][] tabTarifs) {
        return 0;
    }

    // Prix du repassage (ligne 3) : méthode ajoutée, utilisée par Express et Standard
    public double repassage(double[][] tabTarifs) {
        return tabTarifs[3][categorie - 'A'];
    }

    // Prix total de la prestation : ici lavage + séchage
    public double nettoyage(double[][] tabTarifs) {
        return lavage(tabTarifs) + sechage(tabTarifs);
    }
}