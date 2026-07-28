import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {
    private static final String URL =
        "jdbc:postgresql://db.swxdhfszzrbljexgwzor.supabase.co:5432/postgres";
    private static final String USER = "postgres";
    private static final String PASSWORD = "26Rizwan#$%^^";

    public static Connection connect() {
        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connected Successfully!");
            return con;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}