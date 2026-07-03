package wazalendo.db;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    // Le fichier doit être à la racine de ton dossier projet
    private static final String DB_URL = "jdbc:ucanaccess://wazalendo.accdb";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("UCanAccess driver not found.", e);
        }
        return DriverManager.getConnection(DB_URL);
    }
}