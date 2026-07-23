package modele;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Date;
import tools.Database;

public class OrdiEtat {
    int id;
    int idOrdinateur;
    int idEtat;
    Integer idTypeProbleme; // null si état = fonctionnel
    Date date;
    String observation;

    public OrdiEtat() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdOrdinateur() { return idOrdinateur; }
    public void setIdOrdinateur(int idOrdinateur) { this.idOrdinateur = idOrdinateur; }
    public int getIdEtat() { return idEtat; }
    public void setIdEtat(int idEtat) { this.idEtat = idEtat; }
    public Integer getIdTypeProbleme() { return idTypeProbleme; }
    public void setIdTypeProbleme(Integer idTypeProbleme) { this.idTypeProbleme = idTypeProbleme; }
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
    public String getObservation() { return observation; }
    public void setObservation(String observation) { this.observation = observation; }

    public void saveEtat() throws Exception {
        Connection con = null;
        PreparedStatement stmt = null;
        try {
            Database db = new Database();
            con = db.dbconnect();

            String sql = "INSERT INTO ordi_etat (idOrdinateur, idEtat, idTypeProbleme, date, observation) " +
                         "VALUES (?, ?, ?, ?, ?)";
            stmt = con.prepareStatement(sql);
            stmt.setInt(1, idOrdinateur);
            stmt.setInt(2, idEtat);
            if (idTypeProbleme != null) {
                stmt.setInt(3, idTypeProbleme);
            } else {
                stmt.setNull(3, java.sql.Types.INTEGER);
            }
            stmt.setDate(4, new java.sql.Date(date.getTime()));
            stmt.setString(5, observation);
            stmt.executeUpdate();
        } catch (Exception e) {
            throw new Exception("Erreur lors de l'enregistrement de l'etat de l'ordinateur : " + e.getMessage());
        } finally {
            if (stmt != null) stmt.close();
            if (con != null) con.close();
        }
    }
}