import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CompanyDAO {

    // Add a new company
    public static void addCompany(String companyName, String role, double minCgpa, double packageAmount, String location) {

        String sql = "INSERT INTO companies (company_name, role, min_cgpa, package, location) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, companyName);
            ps.setString(2, role);
            ps.setDouble(3, minCgpa);
            ps.setDouble(4, packageAmount);
            ps.setString(5, location);

            ps.executeUpdate();

            System.out.println("Company added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View all companies
    public static void viewAllCompanies() {

        String sql = "SELECT * FROM companies";

        try (Connection con = DatabaseConnection.connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("------------ COMPANY LIST ------------");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("company_name") + " | " +
                        rs.getString("role") + " | " +
                        rs.getDouble("min_cgpa") + " | " +
                        rs.getDouble("package") + " | " +
                        rs.getString("location")
                );

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete company
    public static void deleteCompany(int id) {

        String sql = "DELETE FROM companies WHERE id = ?";

        try (Connection con = DatabaseConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Company deleted successfully!");
            } else {
                System.out.println("Company ID not found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}