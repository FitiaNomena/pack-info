package tools;

import java.sql.Connection;
import java.sql.DriverManager;

public class Database {

    String url = "jdbc:mysql://localhost:3306/packOrdi?useSSL=false&serverTimezone=UTC";
    String user = "root";
    String password = "";

    public Connection dbconnect() throws Exception {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            throw new Exception("Connexion BDD impossible : " + e.getMessage(), e);
        }
    }
}