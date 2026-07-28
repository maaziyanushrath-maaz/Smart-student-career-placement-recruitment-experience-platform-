import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ReportDAO {

    // Report 1: Students sorted by CGPA, highest first
    public static void studentsSortedByCgpa() {
        String sql = "SELECT * FROM students ORDER BY cgpa DESC";

        try (Connection con = DatabaseConnection.connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("---- Students Ranked by CGPA ----");
            int rank = 1;
            while (rs.next()) {
                System.out.println(
                    rank++ + ". " +
                    rs.getString("name") + " | " +
                    rs.getString("department") + " | " +
                    rs.getDouble("cgpa")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Report 2: All applications for a specific company (search by company name)
    public static void applicationsForCompany(String companyName) {
        String sql = "SELECT s.name, s.cgpa, a.status " +
                     "FROM applications a " +
                     "JOIN students s ON a.student_id = s.id " +
                     "JOIN companies c ON a.company_id = c.id " +
                     "WHERE c.company_name = ?";

        try (Connection con = DatabaseConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, companyName);
            ResultSet rs = ps.executeQuery();

            System.out.println("---- Applications for " + companyName + " ----");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println(
                    rs.getString("name") + " | " +
                    rs.getDouble("cgpa") + " | " +
                    rs.getString("status")
                );
            }
            if (!found) {
                System.out.println("No applications found for this company.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Report 3: Search a student by name (case-insensitive partial match)
    public static void searchStudentByName(String namePart) {
        String sql = "SELECT * FROM students WHERE name ILIKE ?";

        try (Connection con = DatabaseConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + namePart + "%");
            ResultSet rs = ps.executeQuery();

            System.out.println("---- Search Results for '" + namePart + "' ----");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("email") + " | " +
                    rs.getDouble("cgpa")
                );
            }
            if (!found) {
                System.out.println("No students found matching that name.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}