import java.util.List;

public class Banque {

    private int id;
    private String nom;
    private String adresse;
    private List<Compte> comptes;

    public Banque(int id, String nom, String adresse) {
        this.id = id;
        this.nom = nom;
        this.adresse = adresse;
    }
}