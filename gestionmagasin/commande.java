package gestionmagasin;
import java.util.ArrayList;
import java.util.List;

public class commande {

    private int idCommande;
    private client client;
    private List<produit> produitsCommandes;
    private double total;

    public commande(int idCommande, client client, List<produit> produitsCommandes) {
        this.idCommande = idCommande;
        this.client = client;
        this.produitsCommandes = new ArrayList<>(produitsCommandes); 
        this.total = calculerTotal();
}


    private double calculerTotal() {
        double somme = 0;
        for (produit p : produitsCommandes) {
            somme += p.getPrix() * p.getQuantite();
        }
        return somme;
    }

    public void afficherDetailsCommande() {
        System.out.println(idCommande);
        client.afficherDetails();
       
        for (produit p : produitsCommandes) {
            p.afficherDetails();
        }
        
        System.out.println("Total de la commande: " + total);
    }

    public int getIdCommande() {return idCommande;}

    public client getClient() {return client;}

    public List<produit> getProduitsCommandes() {
        return produitsCommandes;
    }

    public double getTotal() {return total;}
}
