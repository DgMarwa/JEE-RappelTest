public class TestCompte { 
     public static void main(String[] args) {

        try {
            Compte c1 = new Compte(1, "Marwa", 1000);
            c1.deposer(500);
            c1.retirer(200);
            System.out.println(c1);

            CompteEpargne ce = new CompteEpargne(2, "Ali", 2000, 5);
            System.out.println("Intérêts : " + ce.calculerInterets());

        } catch (MontantNonValideException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}