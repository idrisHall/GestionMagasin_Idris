package gestionmagasin;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author idris
 */

public class magasin {
    private List<produit> produits;

    public magasin() {
        this.produits = new ArrayList<>();
    }

    public void ajouterProduit(produit p) {
        produits.add(p);
        System.out.println("Produit ajouté au magasin : " + p.getNom());
    }

    public void afficherProduitsDisponibles() {
        if (produits.isEmpty()) {
            System.out.println("Aucun produit dispo chef");
        } else {
            System.out.println("Produits disponibles chef :");
            for (produit p : produits) {
                p.afficherDetails();
            }
        }
    }

    public produit trouverProduitParNom(String nom) {
        for (produit p : produits) {
            if (p.getNom().equalsIgnoreCase(nom)) {
                return p;
            }
        }
        return null;
    }

    public List<produit> getProduits() {
        return produits;
    }
}

