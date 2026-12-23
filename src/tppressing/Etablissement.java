/*TRAMIER Jules
 * BARBARO PAUl
 * Groupe CA
 *17/11/2026
 *TP Pressing
 */
package tppressing;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Scanner;
import java.time.LocalDate;
/**
 *
 * @author jules
 */
public class Etablissement {

    private String nom;
    private int nbreClients;                // nombre de clients actuellement enregistrés
    private int nbreDepots;                 // nombre de dépôts effectués
    private Client[] tabClients;            // clients, triés par ordre lexicographique
    private Depot[] tabDepots;              // dépôts, du plus ancien au plus récent
    private double[][] tabTarifs;           // tarifs : 4 lignes (lavage, séchage, détachage, repassage) x 3 colonnes (A, B, C)
    private static final int MAX_CLIENTS = 50;
    private static final int MAX_DEPOTS = 100;
    private static final String FICHIER_CLIENT= "Client.csv";
    private static final String FICHIER_DEPOTS= "Depots.csv";

    // Le constructeur crée les tableaux vides (sans ça, ils valent null et on ne peut rien y mettre)
    public Etablissement(String nom, double[][] tabTarifs) {
        this.nom = nom;
        this.tabTarifs = tabTarifs;
        this.tabClients = new Client[MAX_CLIENTS];
        this.tabDepots = new Depot[MAX_DEPOTS];
        this.nbreClients = 0;
        this.nbreDepots = 0;
    }

    // Affiche l'état de l'établissement : compteurs, puis clients et dépôts
    public void afficher() {
        System.out.println("Etablissement : " + nom);
        System.out.println("Nombre de clients : " + nbreClients + " / " + MAX_CLIENTS);
        System.out.println("Nombre de dépôts : " + nbreDepots + " / " + MAX_DEPOTS);
        System.out.println("Clients :");
        for (int i = 0; i < nbreClients; i++) {
            System.out.println("  " + tabClients[i]);
        }
        System.out.println("Dépôts :");
        for (int i = 0; i < nbreDepots; i++) {
            System.out.println("  " + tabDepots[i]);
        }
    }
    
    // Cherche un client par nom + tel. Retourne le client trouvé, ou null.
    public Client rechercher(String nom, String tel) {
        for (int i = 0; i < nbreClients; i++) {
            if (tabClients[i].getNom().equals(nom) && tabClients[i].getTel().equals(tel)) {
                return tabClients[i];
            }
        }
        return null;
    }

    // Ajoute un client (sans email). Retourne le client ajouté (ou déjà existant), null si tableau plein.
    public Client ajouter(String nom, String tel) {
        return ajouter(nom, tel, null);
    }

    // Ajoute un client (avec email) en gardant le tableau trié.
    public Client ajouter(String nom, String tel, String email) {
        Client existant = rechercher(nom, tel);
        if (existant != null) {
            return existant;                 // client déjà connu : on ne le duplique pas
        }
        if (nbreClients >= MAX_CLIENTS) {
            return null;                     // tableau plein
        }
        Client c;
        if (email == null) {
            c = new Client(nom, tel);
        } else {
            c = new Client(nom, tel, email);
        }
        // 1) trouver la position : on avance tant que le nouveau client doit être placé après
        int pos = 0;
        while (pos < nbreClients && c.placerApres(tabClients[pos])) {
            pos++;
        }
        // 2) décaler vers la droite les clients à partir de pos pour faire de la place
        for (int i = nbreClients; i > pos; i--) {
            tabClients[i] = tabClients[i - 1];
        }
        // 3) insérer
        tabClients[pos] = c;
        nbreClients++;
        return c;
    }

    private double enregistrer(Client client, Prestation prest) {   // Méthode privée commune aux 3 "ajouter" enregistre le dépôt et retourne le prix.
        if (nbreDepots >= MAX_DEPOTS) {
            return -1;    // Retourne -1 si le tableau est plein.
        }
        double prix = prest.nettoyage(tabTarifs);
        tabDepots[nbreDepots] = new Depot(nbreDepots + 1, client, prest, prix, LocalDateTime.now());
        nbreDepots++;
        return prix;
    }

    // Dépôt en prestation express (repassage en option)
    public double ajouter(Client client, char categorie, boolean repassage) {
        return enregistrer(client, new PrestationExpress(categorie, repassage));
    }

    // Dépôt en prestation standard
    public double ajouter(Client client, char categorie) {
        return enregistrer(client, new PrestationStandard(categorie));
    }

    // Dépôt en prestation intensive (typeTache : 1 sueur, 2 vin, 3 graisse, 4 encre)
    public double ajouter(Client client, char categorie, int typeTache) {
        return enregistrer(client, new PrestationIntensive(categorie, typeTache));
    }
    //méthode pour enregistrer le dépôt d’un vêtement 
public void deposer() {
        Scanner sc = new Scanner(System.in); 
        System.out.println("voulez vous déposer un vêtement?");
        String encore = sc.nextLine();
        double prix;
        System.out.println("Quelle est votre nom? ");                                 // demande à client son nom et sont tel
        String nom = sc.nextLine();
        System.out.println("Quelle est votre numero de téléphone? ");
        String tel = sc.nextLine();
        Client c = rechercher(nom, tel);                                             // vérifie qu'il reste de la place
        if (c == null) {
            c = ajouter(nom, tel, null);
            if (c == null) {
                System.out.println("Le tableau est plein il n'y à plus de place");
            }
            return;
        }
        while (encore.equals("oui")) {   //Boucle while pour pouvoir déposer plusieur vêtements
            System.out.println("Quelle est la catégorie de votre vêtement A(léger), B(moyen) ou C(lourd) ? "); //demande la categorie du vêtement du client
            char categorie = sc.nextLine().charAt(0);
            System.out.println("Quelle préstation voulez vous Standard, Express ou Intensive?"); //demmande le type de prestation voulu
            String choix = sc.nextLine();
            switch (choix) {                                                                     // Enregistre le depot en fonction de la prestation et calcule le prix
                case "Standard": {
                    prix = ajouter(c, categorie);
                }
                case "Express": {
                    System.out.println("Avec un repassage?");
                    String rep = sc.nextLine();
                    boolean repassage = rep.equalsIgnoreCase("oui");
                    prix = ajouter(c, categorie, repassage);
                }
                case "Intensive": {
                    System.out.println("Quelle est le type de la tache? 1 sueur, 2 vin, 3 graisse, 4 encre");
                    int typeTache = sc.nextInt();
                    prix = ajouter(c, categorie, typeTache);
                }
                if (prix != -1) {                                                          //verifie que le tableau n'est pas plein
                    System.out.println("Dépôt enregistré. Prix : " + prix + " euros");
                } else {
                    System.out.println("Dépôt impossible le tableau est plein.");
                    System.out.println("voulez vous déposer un autre vêtement?");  //demande s'il y a un autre vêtement à enregesitrer (pour la boucle)
                    encore = sc.nextLine();
                }

            }
        }
    }
        // méthode pour afficher les dépots à une date donné
    public void lister(LocalDate date) {
        boolean trouve = false;                          // Pour savoir s'il y à des dépots à afficher 
        for (int i = 0; i < tabDepots.length; i++) {
            LocalDate dateDepot = tabDepots[i].getDateD().toLocalDate();            //toLocalDate pour ne garder que la date
            if (date.equals(dateDepot)) {
                System.out.println(tabDepots[i]);
                trouve = false;
            }
        }
        if (trouve == false) {
            System.out.println("Aucun dépôt trouvé à cette date");
        }
    }
        // méthode pour afficher les dépots d'un client enter deux dates
    public void lister(String nom, String tel, LocalDate dateDeb, LocalDate dateFin) {
        Client c = rechercher(nom, tel);
        if (c == null) {
            System.out.println("le client n'aparraît pas dans la liste");         // vérifie si le client n'est pas dans la liste
            return;
        }

        boolean trouve = false;
        for (int i = 0; i <= tabDepots.length; i++) {
            LocalDate dateDepot = tabDepots[i].getDateD().toLocalDate();          //toLocalDate pour ne garder que la date
            Client e = tabDepots[i].getClient();
            if ((dateDepot.equals(dateDeb) || dateDepot.isAfter(dateDeb)) && (dateDepot.equals(dateFin) || dateDepot.isBefore(dateFin)) && e == c) {      // pour ne garder que les dépots entre les dates données et du client voulue.
                System.out.println(tabDepots[i]);
                trouve = true;
            }
        }

        if (trouve == false) {
            System.out.println("Aucun dépot de ce client n'a été trouvé entre ces dates là");
        }
    }

    //méthode pour enregistrer le retrait d’un vêtement 
    public void retirer() {
        Scanner sc = new Scanner(System.in);                                       // demande le nom et le tel du client
        System.out.println("Quelle est votre nom? ");
        String nom = sc.nextLine();
        System.out.println("Quelle est votre numero de téléphone? ");
        String tel = sc.nextLine();
        Client c = rechercher(nom, tel);
        if (c == null) {
            System.out.println("le client n'aparraît pas dans la liste");         // vérifie si le client n'est pas dans la liste
            return;
        }
        boolean trouve = false;  // Pour savoir s'il y à des vêtements à récuppérer
        for (int i = 0; i < nbreDepots; i++) {
            if (tabDepots[i].getClient() == c && tabDepots[i].estRetire() == false) { //cherche les vêtements à récuppérer
                if (trouve == false) {
                    System.out.println("voici le.s vêtement.s récuppérés");
                }
                System.out.println(tabDepots[i]);
                trouve = true;
            }
        }
        if (trouve == false) {
            System.out.println("Aucun vêtement a récuppérer");
            return;
        }

        for (int i = 0; i < nbreDepots; i++) {
            if (tabDepots[i].getClient() == c && tabDepots[i].estRetire() == false) {
                tabDepots[i].retirer();
                System.out.println("Récupération enregistré"); //enregistre la récuppérétion du vêtemnt et l'annonce à l'utilisateur
            }
        }
    }
    
    public void versFichierClients() throws IOException{
       FileWriter fw = new FileWriter(FICHIER_CLIENT);
        for (int i=0; i < nbreClients; i++){
         String date = tabClients[i].versFichier();
         fw.write(date + System.lineSeparator());
       }
     fw.close();
    }
    public void depuisFichierClients() throws FileNotFoundException, IOException{
        FileReader fr = new FileReader(FICHIER_CLIENT);
        BufferedReader br = new BufferedReader(fr);
        String line = br.readLine();
        nbreClients=0;
        while(line != null){
            Client cl=null;
            String[] infos = line.split(":");
            if(infos.length==2){
                cl=new Client(infos[0],infos[1]);
            }
            else{
                cl = new Client(infos[0],infos[1],infos[2]);
            }
            tabClients[nbreClients++]=cl;
            line = br.readLine();
        }
        fr.close();
    }
    public void versFichierDepots() throws IOException {
        FileWriter fw = new FileWriter(FICHIER_DEPOTS);
        for (int i = 0; i < nbreDepots; i++) {
            String date = tabDepots[i].versFichier();
            fw.write(date + System.lineSeparator());
        }
        fw.close();
    }

    public void depuisFichierDepots() throws FileNotFoundException, IOException {
        FileReader fr = new FileReader(FICHIER_DEPOTS);
        BufferedReader br = new BufferedReader(fr);
        String line = br.readLine();
        nbreDepots = 0;
        while (line != null) {
            String[] infos = line.split(";");
            Client cl = rechercher(infos[1], infos[2]);
            Depot dp = new Depot(Integer.parseInt(infos[0]), cl, new PrestationStandard('A'), Double.parseDouble(infos[3]), LocalDateTime.parse(infos[4]));
            tabDepots[nbreDepots++] = dp;
            line = br.readLine();
        }
        fr.close();
    }
}
