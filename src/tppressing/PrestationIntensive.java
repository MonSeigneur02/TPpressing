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
public class PrestationIntensive extends PrestationStandard {

    private int typeTache;   // 1 : sueur, 2 : vin, 3 : graisse, 4 : encre
    private static final double[] MAJORATIONS = {0.10, 0.20, 0.30, 0.40};   // 10%, 20%, 30%, 40%

    public PrestationIntensive(char categorie, int typeTache) {
        super(categorie);
        this.typeTache = typeTache;
    }

    public String toString() {
        return super.toString() + " type de tache : " + typeTache;
    }

    // Majoration associée à la tache (typeTache commence à 1, le tableau à 0)
    private double majoration() {
        return MAJORATIONS[typeTache - 1];
    }

    // Lavage majoré : prix normal x (1 + majoration)
    public double lavage(double[][] tabTarifs) {
        return super.lavage(tabTarifs) * (1 + majoration());
    }

    // Détachage majoré
    public double detachage(double[][] tabTarifs) {
        return super.detachage(tabTarifs) * (1 + majoration());
    }
}
