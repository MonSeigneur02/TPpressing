/*TRAMIER Jules
 * BARBARO PAUl
 * Groupe CA
 *17/11/2026
 *TP Pressing
 */
package tppressing;

import java.time.LocalDateTime;

/**
 *
 * @author jules
 */
public class Depot {

    private int num;                // numéro du dépôt
    private Client client;          // client qui a déposé le vêtement
    private Prestation prest;       // prestation choisie
    private double prix;            // prix de la prestation
    private LocalDateTime dateD;    // date et heure du dépôt
    private LocalDateTime dateR;    // date et heure de récupération (null tant que non récupéré)

    public Depot(int num, Client client, Prestation prest, double prix, LocalDateTime dateD) {
        this.num = num;
        this.client = client;
        this.prest = prest;
        this.prix = prix;
        this.dateD = dateD;
    }


    public LocalDateTime getDateD() {
        return dateD;
    }
    @Override
    public String toString() {
        return num + " " + client + " " + prest + " " + prix + " euros, déposé le " + dateD;
    }
    public void retirer(){
         if (dateR == null) {
            dateR = LocalDateTime.now();
        }
         else {
             System.out.print("L'article à déja été retiré.");
         } 
    }

    public String versFichier() {
        return num + ";" + client.getNom() + ";" + client.getTel() + ";" + prix + ";" + dateD;
    }
    // Getters : nécessaires car les attributs sont privés

    public Client getClient() {
        return client;
    }

    public boolean estRetire() {
        return dateR != null;
    }
}
