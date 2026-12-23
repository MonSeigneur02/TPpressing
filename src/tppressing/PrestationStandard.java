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
public class PrestationStandard extends Prestation {

    public PrestationStandard(char categorie) {
        super(categorie);
    }

    public String toString() {
        return super.toString();
    }

    // Ici le détachage existe : ligne 2 du tableau des tarifs
    public double detachage(double[][] tabTarifs) {
        return tabTarifs[2][getCategorie() - 'A'];
    }

    // Prix total : des 4 phases
    public double nettoyage(double[][] tabTarifs) {
        return lavage(tabTarifs) + sechage(tabTarifs)
             + detachage(tabTarifs) + repassage(tabTarifs);
    }
}
