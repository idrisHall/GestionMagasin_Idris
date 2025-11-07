package gestionmagasin;

public class client {
    private int id;
    private String nom;
    private String email;

    public client(int id, String nom, String email) {
        this.id = id;
        this.nom = nom;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void afficherDetails() {
        System.out.println("Client ID: " + id);
        System.out.println("Nom: " + nom);
        System.out.println("Email: " + email);
    }
}
