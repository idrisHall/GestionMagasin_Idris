package gestionmagasin;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

/**
 *
 * @author idris
 */
public class GestionMagasin {

   
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        client client1 = new client(1, "Idris", "idris.halloumi@efrei.net");
        client client2 = new client(2, "Imman", "imman.halloumi@efrei.net");

        magasin monMagasin = new magasin();
        Panier panierClient = new Panier();

        monMagasin.ajouterProduit(new produit(1, "iphone", 1.5, 10));
        monMagasin.ajouterProduit(new produit(2, "ipad", 2.0, 5));
        monMagasin.ajouterProduit(new produit(3, "macbook", 3.5, 3));

        System.out.println("Menu Magasin");
            System.out.println("1. Afficher les produits disponibles");
            System.out.println("2. Ajouter un produit au panier");
            System.out.println("3. Afficher le panier");
            System.out.println("4. Passer la commande");
            System.out.println("5. Quitter");
            System.out.print("Choix : ");
            int choix = scanner.nextInt();
            scanner.nextLine();
            
        switch (choix) {
                case 1:
                    monMagasin.afficherProduitsDisponibles();
                    break;

                case 2:
                    System.out.print("Nom du produit : ");
                    String nomProduit = scanner.nextLine();
                    produit p = monMagasin.trouverProduitParNom(nomProduit);
                    if (p != null) {
                        System.out.print("Quantité : ");
                        int qte = scanner.nextInt();
                        scanner.nextLine();
                        produit produitAjoute = new produit(p.getId(), p.getNom(), p.getPrix(), qte);
                        panierClient.ajouterProduit(produitAjoute);
                    } else {
                        System.out.println("Produit introuvable.");
                    }
                    break;

                case 3:
                    panierClient.afficherPanier();
                    break;

                case 4:
                    List<produit> produitsCommande = new ArrayList<>(panierClient.getProduits());
                    commande commandeClient = new commande(1, client1, produitsCommande);
                    commandeClient.afficherDetailsCommande();
                    break;

                case 5:
                    break;

                default:
                    System.out.println("Choix invalide.");
            }
    }
    
}
