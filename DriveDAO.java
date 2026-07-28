import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DriveDAO {

    // Insert a new placement drive
    public static void addDrive(int companyId, String driveName, String jobRole,
                                 String driveDate, String lastDateToApply) throws SQLException {
        String sql = "INSERT INTO placement_drives (company_id, drive_name, job_role, drive_date, last_date_to_apply) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, companyId);
            ps.setString(2, driveName);
            ps.setString(3, jobRole);
            ps.setString(4, driveDate);        // 'YYYY-MM-DD'
            ps.setString(5, lastDateToApply);  // 'YYYY-MM-DD'

            ps.executeUpdate();
        }
    }

    // View all placement drives
    public static void viewDrives() throws SQLException {
        String sql = "SELECT * FROM placement_drives";

        try (Connection con = DatabaseConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- Placement Drives ---");
            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("id") +
                        " | Company ID: " + rs.getInt("company_id") +
                        " | Drive: " + rs.getString("drive_name") +
                        " | Role: " + rs.getString("job_role") +
                        " | Drive Date: " + rs.getDate("drive_date") +
                        " | Last Date to Apply: " + rs.getDate("last_date_to_apply")
                );
            }
        }
    }

    // Delete a placement drive by ID
    public static void deleteDrive(int id) throws SQLException {
        String sql = "DELETE FROM placement_drives WHERE id = ?";

        try (Connection con = DatabaseConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}