import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ConnexionDb {

    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/banque";
        String user = "postgres";
        String password = "0000"; 

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connexion réussie ✅");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM compte");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("proprietaire") + " | " +
                    rs.getDouble("solde")
                );
            }

            conn.close();

        } catch (Exception e) {
            System.out.println("Erreur ❌");
            e.printStackTrace();
        }
    }
}
//java -cp "postgresql-42.7.10.jar;." TestCompte