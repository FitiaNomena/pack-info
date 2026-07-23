package modele;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.Vector;

import tools.Database;

public class Modele {
    int id;
    String libelle;
    int idMarque;
    String reference;

    public Modele(int id, String libelle, int idMarque, String reference) {
        this.id = id;
        this.libelle = libelle;
        this.idMarque = idMarque;
        this.reference = reference;
    }

    public Modele() {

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

    public int getIdMarque() {
        return idMarque;
    }

    public void setIdMarque(int idMarque) {
        this.idMarque = idMarque;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

        
    
}
