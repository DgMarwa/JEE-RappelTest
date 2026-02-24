public class Compte {
    private int id;
    private String propreitaire;
    private double solde;


    public Compte (int id, String propreitaire, double solde) {
        this.id = id;
        this.propreitaire = propreitaire;
        this.solde = solde;

    }
    public int getId() {
        return id;
    }
    public String getPropreitaire() {
        return propreitaire;
    }
    public  double getSolde() {
        return solde;
    }
    public void setId (int id) {
        this.id = id;
    }
    public void setPropreitaire (String propreitaire){
        this.propreitaire = propreitaire;
    }
    public void setSolde (double solde) {
        this.solde = solde;
    }

     // Méthode deposer
    public void deposer(double montant) throws MontantNonValideException {
        if (montant <= 0) {
            throw new MontantNonValideException("Montant invalide pour dépôt !");
        }
        solde += montant;
    }

    // Méthode retirer
    public void retirer(double montant) throws MontantNonValideException {
        if (montant <= 0 || montant > solde) {
            throw new MontantNonValideException("Montant invalide pour retrait !");
        }
        solde -= montant;
    }

@Override
        public String toString() {
            return"Compte : id=" +id+ ",propreitaire=" +propreitaire+ ",solde=" +solde;
        }
    }



