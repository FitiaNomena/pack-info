package modele;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.Vector;
import tools.Database;

public class Etat {
    int id;
    String libelle;

    public Etat() {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Vector<Etat> findAll() throws Exception {
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;

        Vector<Etat> liste = new Vector<>();

        try {

            Database db = new Database();
            con = db.dbconnect();
            st = con.createStatement(); 
            rs = st.executeQuery("SELECT id, libelle FROM etat");

                while (rs.next()) {
                Etat etat = new Etat();
                etat.setId(rs.getInt("id"));
                etat.setLibelle(rs.getString("libelle"));
                liste.add(etat);
            }

        } catch (Exception e) {
            throw new Exception("Erreur lors de la récupération des états : " + e.getMessage());
        } finally {
            if (rs != null) {
                rs.close();
            }
            if (st != null) {
                st.close();
            }
            if (con != null) {
                con.close();
            }
        }
        return liste;
    }

    
}
