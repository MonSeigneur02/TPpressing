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
public class Client {

    private String nom;     // nom du client
    private String tel;     // numéro de téléphone
    private String email;   // adresse électronique (peut rester null)

    // Constructeur sans email
    public Client(String nom, String tel) {
        this.nom = nom;
        this.tel = tel;
    }

    // Constructeur avec email
    public Client(String nom, String tel, String email) {
        this.nom = nom;
        this.tel = tel;
        this.email = email;
    }

    // Getters : nécessaires car les attributs sont privés
    public String getNom() { 
        return nom; 
    }
    public String getTel() { 
        return tel; 
    }
     @Override
    // Texte décrivant le client (l'email n'est affiché que s'il existe)
    public String toString() {
        String s = nom + " " + tel;
        if (email != null) {
            s = s + " " + email;
        }
        return s;
    }

    //Compare deux clients dans l'ordre lexicographique (nom, puis tel). 
    //Retourne true si CE client doit être placé APRÈS "autre" dans le tableau.
    
    public boolean placerApres(Client autre) {
        int cmp = this.nom.compareTo(autre.nom);   // comparaison des noms
        if (cmp != 0) {
            return cmp > 0;                        // noms différents : le nom décide
        }
        return this.tel.compareTo(autre.tel) > 0;  // même nom : le tel décide
    }
    public String versFichier(){
        String data=nom+";"+tel;
        if (email==null || email.equals(" ")){
           data += ";"+ email; 
        }
       return data;
    }
}