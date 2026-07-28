import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ApplicationDAO {

    public static boolean isEligible(int studentId, int companyId) {
        String studentSql = "SELECT cgpa FROM students WHERE id = ?";
        String companySql = "SELECT min_cgpa FROM companies WHERE id = ?";

        double studentCgpa = -1;
        double minCgpa = -1;

        try (Connection con = DatabaseConnection.connect()) {

            try (PreparedStatement ps = con.prepareStatement(studentSql)) {
                ps.setInt(1, studentId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    studentCgpa = rs.getDouble("cgpa");
                } else {
                    System.out.println("Student not found!");
                    return false;
                }
            }

            try (PreparedStatement ps = con.prepareStatement(companySql)) {
                ps.setInt(1, companyId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    minCgpa = rs.getDouble("min_cgpa");
                } else {
                    System.out.println("Company not found!");
                    return false;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

        return studentCgpa >= minCgpa;
    }

    public static void apply(int studentId, int companyId) {
        if (!isEligible(studentId, companyId)) {
            System.out.println("Not eligible for this company. Application rejected.");
            return;
        }

        String sql = "INSERT INTO applications (student_id, company_id, status) VALUES (?, ?, 'Applied')";

        try (Connection con = DatabaseConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setInt(2, companyId);
            ps.executeUpdate();

            System.out.println("Application submitted successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void viewAllApplications() {
        String sql = "SELECT a.id, s.name, c.company_name, a.status " +
                     "FROM applications a " +
                     "JOIN students s ON a.student_id = s.id " +
                     "JOIN companies c ON a.company_id = c.id";

        try (Connection con = DatabaseConnection.connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("---- Application List ----");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("company_name") + " | " +
                    rs.getString("status")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}