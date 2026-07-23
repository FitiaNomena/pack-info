package modele;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Vector;
import tools.Database;

public class Ordinateur {
    int id;
    int idModele;
    int idMarque;
    int ram;
    int disque;
    String processeur;
    String nomModele;
    String nomMarque;

    public Ordinateur(int id, int idModele, int idMarque, int ram, int disque, String processeur, String nomModele,
            String nomMarque) {
        this.id = id;
        this.idModele = idModele;
        this.idMarque = idMarque;
        this.ram = ram;
        this.disque = disque;
        this.processeur = processeur;
        this.nomModele = nomModele;
        this.nomMarque = nomMarque;
    }

    public Ordinateur() {
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdModele() { return idModele; }
    public void setIdModele(int idModele) { this.idModele = idModele; }

    public int getIdMarque() { return idMarque; }
    public void setIdMarque(int idMarque) { this.idMarque = idMarque; }

    public int getRam() { return ram; }
    public void setRam(int ram) { this.ram = ram; }

    public int getDisque() { return disque; }
    public void setDisque(int disque) { this.disque = disque; }

    public String getProcesseur() { return processeur; }
    public void setProcesseur(String processeur) { this.processeur = processeur; }

    public String getNomModele() { return nomModele; }
    public void setNomModele(String nomModele) { this.nomModele = nomModele; }

    public String getNomMarque() { return nomMarque; }
    public void setNomMarque(String nomMarque) { this.nomMarque = nomMarque; }

    public void delete() throws Exception {
        Connection con = null;
        Statement st = null;
        try {
            Database db = new Database();
            con = db.dbconnect();
            String sql = "Delete From Ordinateur where id = " + id;
            st = con.createStatement();
            st.executeUpdate(sql);
        } catch (Exception e) {
            throw new Exception("Erreur lors de la suppression de l'ordinateur : " + e.getMessage());
        } finally {
            if (st != null) st.close();
            if (con != null) con.close();
        }
    }

    public Vector<Modele> getModele() {
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;
        Vector<Modele> modeles = new Vector<>();
        try {
            Database db = new Database();
            con = db.dbconnect();
            st = con.createStatement();
            rs = st.executeQuery("SELECT id, libelle, idMarque, reference FROM modele");
            while (rs.next()) {
                Modele m = new Modele();
                m.setId(rs.getInt("id"));
                m.setLibelle(rs.getString("libelle"));
                m.setIdMarque(rs.getInt("idMarque"));
                m.setReference(rs.getString("reference"));
                modeles.add(m);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception ignored) {}
            try { if (st != null) st.close(); } catch (Exception ignored) {}
            try { if (con != null) con.close(); } catch (Exception ignored) {}
        }
        return modeles;
    }

    public void save() throws Exception {
        Connection con = null;
        Statement stmt = null;
        try {
            Database db = new Database();
            con = db.dbconnect();
            String sql = "INSERT INTO ordinateur (idModele, ram, disque, processor) VALUES (" +
                    idModele + ", " + ram + ", " + disque + ", '" + processeur + "')";
            stmt = con.createStatement();
            stmt.executeUpdate(sql);
        } catch (Exception e) {
            throw new Exception("Erreur lors de l'enregistrement de l'ordinateur : " + e.getMessage());
        } finally {
            if (stmt != null) stmt.close();
            if (con != null) con.close();
        }
    }

    public Vector<Ordinateur> findAll() throws Exception {
    Connection con = null;
    Statement st = null;
    ResultSet rs = null;

    Vector<Ordinateur> ordinateurs = new Vector<>();

    try {
        Database db = new Database();
        con = db.dbconnect();

        st = con.createStatement();
        rs = st.executeQuery("SELECT " +
                "o.id as id_ordi, " +
                "o.idModele, " +
                "o.ram, " +
                "o.disque, " +
                "o.processor, " +
                "m.libelle as nom_modele, " +
                "ma.libelle as nom_marque " +
                "FROM ordinateur o " +
                "LEFT JOIN modele m ON o.idModele = m.id " +
                "LEFT JOIN marque ma ON m.idMarque = ma.id");

        while (rs.next()) {
            Ordinateur o = new Ordinateur();
            o.setId(rs.getInt("id_ordi"));
            o.setIdModele(rs.getInt("idModele"));
            o.setRam(rs.getInt("ram"));
            o.setDisque(rs.getInt("disque"));
            o.setProcesseur(rs.getString("processor"));
            o.setNomModele(rs.getString("nom_modele"));
            o.setNomMarque(rs.getString("nom_marque"));
            ordinateurs.add(o);
        }

    } finally {
        if (rs != null) rs.close();
        if (st != null) st.close();
        if (con != null) con.close();
    }

    return ordinateurs;
}

    public void update() throws Exception {
        Connection con = null;
        Statement stmt = null;
        try {
            Database db = new Database();
            con = db.dbconnect();
            String sql = "UPDATE ordinateur SET idModele = " + idModele + ", ram = " + ram + ", disque = " + disque
                    + ", processor = '" + processeur + "' WHERE id = " + id;
            stmt = con.createStatement();
            stmt.executeUpdate(sql);
        } catch (Exception e) {
            throw new Exception("Erreur lors de la mise à jour de l'ordinateur : " + e.getMessage());
        } finally {
            if (stmt != null) stmt.close();
            if (con != null) con.close();
        }
    }

    public void findById(int id) throws Exception {
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;
        try {
            Database db = new Database();
            con = db.dbconnect();
            st = con.createStatement();
            rs = st.executeQuery("SELECT " +
                    "o.id as id_ordi, " +
                    "o.idModele, " +
                    "o.ram, " +
                    "o.disque, " +
                    "o.processor, " +
                    "m.libelle as nom_modele, " +
                    "ma.libelle as nom_marque " +
                    "FROM ordinateur o " +
                    "JOIN modele m ON o.idModele = m.id " +
                    "JOIN marque ma ON m.idMarque = ma.id WHERE o.id = " + id);
            if (rs.next()) {
                this.setId(rs.getInt("id_ordi"));
                this.setIdModele(rs.getInt("idModele"));
                this.setRam(rs.getInt("ram"));
                this.setDisque(rs.getInt("disque"));
                this.setProcesseur(rs.getString("processor"));
                this.setNomModele(rs.getString("nom_modele"));
                this.setNomMarque(rs.getString("nom_marque"));
            } else {
                throw new Exception("Ordinateur avec l'ID " + id + " non trouvé.");
            }
        } finally {
            if (rs != null) rs.close();
            if (st != null) st.close();
            if (con != null) con.close();
        }
    }
}