package modele;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.LinkedHashMap;
import java.util.Map;
import tools.Database;


public class Statistique {

    private int compterParEtat(String libelleEtat, java.sql.Date date) throws Exception {
        Connection con = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        int nombre = 0;
        try {
            Database db = new Database();
            con = db.dbconnect();
            String sql = "SELECT COUNT(d.idOrdinateur) AS nombre " +
                         "FROM ordi_etat d " +
                         "JOIN etat e ON d.idEtat = e.id " +
                         "WHERE e.libelle = ? AND d.date = ?";
            stmt = con.prepareStatement(sql);
            stmt.setString(1, libelleEtat);
            stmt.setDate(2, date);
            rs = stmt.executeQuery();
            if (rs.next()) {
                nombre = rs.getInt("nombre");
            }
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (con != null) con.close();
        }
        return nombre;
    }

    public int getNombreFonctionnel(java.sql.Date date) throws Exception {
        return compterParEtat("en service", date);
    }

    public int getNombreNonFonctionnel(java.sql.Date date) throws Exception {
        return compterParEtat("en panne", date);
    }

    public Map<String, Integer> getRepartitionProblemes(java.sql.Date date) throws Exception {
        Connection con = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Map<String, Integer> repartition = new LinkedHashMap<>();
        try {
            Database db = new Database();
            con = db.dbconnect();
            String sql = "SELECT tp.type AS type_probleme, COUNT(*) AS nombre " +
                         "FROM ordi_etat d " +
                         "JOIN etat e ON d.idEtat = e.id " +
                         "JOIN type_probleme tp ON d.idTypeProbleme = tp.id " +
                         "WHERE e.libelle = 'en panne' AND d.date = ? " +
                         "GROUP BY tp.type";
            stmt = con.prepareStatement(sql);
            stmt.setDate(1, date);
            rs = stmt.executeQuery();
            while (rs.next()) {
                repartition.put(rs.getString("type_probleme"), rs.getInt("nombre"));
            }
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (con != null) con.close();
        }
        return repartition;
    }
}
