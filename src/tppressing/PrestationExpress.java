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
public class PrestationExpress extends Prestation {

    private boolean repassage;   // true si le client veut faire repasser son vêtement

    public PrestationExpress(char categorie, boolean repassage) {
        super(categorie);
        this.repassage = repassage;
    }

    public String toString() {
        return super.toString() + " Repassage : " + repassage;
    }

    // Prix total : lavage + séchage (hérité), plus le repassage si demandé
    public double nettoyage(double[][] tabTarifs) {
        double prix = super.nettoyage(tabTarifs);
        if (repassage) {
            prix = prix + repassage(tabTarifs);
        }
        return prix;
    }
}
