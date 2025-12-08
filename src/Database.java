import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {

    // SQLite DB file will be created in your project folder
    private static final String URL = "jdbc:sqlite:CTP.db";

    // Load SQLite JDBC driver (helps avoid "No suitable driver" issues)
    static {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    // Get a connection to the database
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    // Create tables if they don't exist
    public static void init() {
        // Table: info
        String sqlInfo =
                "CREATE TABLE IF NOT EXISTS info (" +
                        "   Username TEXT PRIMARY KEY," +
                        "   Email TEXT," +
                        "   Weight INT," +
                        "   Height INT," +
                        "   Age INT," +
                        "   Gender TEXT," +
                        "   BMR REAL" +
                        ");";

        // Table: weightLoss
        String sqlWeightLoss =
                "CREATE TABLE IF NOT EXISTS weightLoss (" +
                        "   ID INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "   Username TEXT," +
                        "   Desiredweight INT," +
                        "   ActivityFactor REAL," +
                        "   RateOfLoss INT," +
                        "   BMR INT," +
                        "   CalorieDaily INT," +
                        "   Duration INT" +
                        ");";


        // Table: logorsign
        String sqlLogOrSign =
                "CREATE TABLE IF NOT EXISTS logorsign (" +
                        "   Username TEXT PRIMARY KEY," +
                        "   Email TEXT," +
                        "   Password TEXT" +
                        ");";

        // Table: macros
        String sqlMacros =
                "CREATE TABLE IF NOT EXISTS macros (" +
                        "   Username TEXT PRIMARY KEY," +
                        "   Protein INT," +
                        "   Fat INT," +
                        "   Carbs INT" +
                        ");";


        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sqlInfo);
            stmt.execute(sqlLogOrSign);
            stmt.execute(sqlMacros);
            stmt.execute(sqlWeightLoss);

            System.out.println("Database initialized successfully.");
        } catch (SQLException e) {
            System.out.println("Error initializing database:");
            e.printStackTrace();
        }
    }
}
