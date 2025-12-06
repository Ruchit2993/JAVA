import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DatabaseHelper {

    private static final String URL = "jdbc:sqlite:resumes.db";

    public static void createDatabase() {
        try (Connection conn = DriverManager.getConnection(URL)) {
            if (conn != null) {
                String createTableSQL = "CREATE TABLE IF NOT EXISTS users ("
                        + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                        + "name TEXT NOT NULL, "
                        + "email TEXT NOT NULL, "
                        + "phone TEXT NOT NULL, "
                        + "skills TEXT NOT NULL"
                        + ");";
                conn.createStatement().execute(createTableSQL);
                System.out.println("Database created and table ready!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void saveUser(String name, String email, String phone, String skills) {
        String insertSQL = "INSERT INTO users(name, email, phone, skills) VALUES(?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {

            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setString(3, phone);
            pstmt.setString(4, skills);

            pstmt.executeUpdate();
            System.out.println("User details saved!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
