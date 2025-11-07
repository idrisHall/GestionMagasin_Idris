package gestionmagasin;

import java.util.ArrayList;
import java.util.List;

public class Panier {
    private List<produit> produits;

    public Panier() {
        this.produits = new ArrayList<>();
    }

    public void ajouterProduit(produit produit) {
        produits.add(produit);
        System.out.println("Produit ajouté : " + produit.getNom());
    }

    public void supprimerProduit(produit produit) {
        produits.remove(produit);
    }

    public void afficherPanier() {
       if (produits.isEmpty()) {
            System.out.println("Le panier est vide.");
        } else {
            System.out.println("Contenu du panier :");
            for (produit p : produits) {
                p.afficherDetails();
            }
        }
    }

    public double calculerTotal() {
       double total = 0;
        for (produit p : produits) {
            total += p.getPrix() * p.getQuantite();
        }
        return total;
    }
    
    public List<produit> getProduits() {
        return produits;
    }

}