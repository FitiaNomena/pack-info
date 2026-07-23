package modele;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.util.Vector;
import tools.Database;
public class Utilisateur {
    int id;
    String login;
    String motDePasse;
    String role;

    public Utilisateur() {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    boolean checkLogin(String login, String motDePasse) throws Exception {
        Connection con = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        boolean userExists = false;


        try {
            Database db = new Database();
            con = db.dbconnect();
            String sql = "SELECT * FROM utilisateur WHERE login = ? AND mot_de_passe = ?";
            stmt = con.prepareStatement(sql);
            stmt.setString(1, login);
            stmt.setString(2, motDePasse);
            rs = stmt.executeQuery();
            if (rs.next()) {
                userExists = true;
            }

        } catch (Exception e) {
            throw new Exception("erreur lors de la verification du login et du mot de passe");
        } finally {
            if (rs != null)
                rs.close();
            if (stmt != null)
                stmt.close();
            if (con != null)
                con.close();
        }

        return userExists;
    }
    
}
