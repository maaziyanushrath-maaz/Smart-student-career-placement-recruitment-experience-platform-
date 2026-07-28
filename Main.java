import java.sql.Connection;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Connection con = DatabaseConnection.connect();

        if (con != null) {
            System.out.println("✅ Connected to Supabase PostgreSQL");
        } else {
            System.out.println("❌ Connection Failed");
            return;
        }

        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {

            printMenu();
            System.out.print("Enter your choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input.");
                continue;
            }

            switch (choice) {

                case 1:
                    addStudent(sc);
                    break;

                case 2:
                    StudentDAO.viewAllStudents();
                    break;

                case 3:
                    updateCgpa(sc);
                    break;

                case 4:
                    deleteStudent(sc);
                    break;

                case 5:
                    addCompany(sc);
                    break;

                case 6:
                    CompanyDAO.viewAllCompanies();
                    break;

                case 7:
                    deleteCompany(sc);
                    break;

                case 8:
                    applyForCompany(sc);
                    break;

                case 9:
                    ApplicationDAO.viewAllApplications();
                    break;

                case 10:
                    System.out.println("Results feature not implemented yet.");
                    break;

                case 11:
                    System.out.println("Exiting...");
                    running = false;
                    break;

                case 12:
                    ReportDAO.studentsSortedByCgpa();
                    break;

                case 13:
                    applicationsForCompany(sc);
                    break;

                case 14:
                    searchStudentByName(sc);
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

            System.out.println();
        }

        sc.close();
    }

    private static void printMenu() {

        System.out.println("==============================");
        System.out.println(" CAMPUS PLACEMENT MANAGEMENT");
        System.out.println("==============================");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Update Student CGPA");
        System.out.println("4. Delete Student");
        System.out.println("5. Add Company");
        System.out.println("6. View Companies");
        System.out.println("7. Delete Company");
        System.out.println("8. Apply for Company");
        System.out.println("9. View Applications");
        System.out.println("10. View Results");
        System.out.println("11. Exit");
        System.out.println("---- Reports ----");
        System.out.println("12. Students Ranked by CGPA");
        System.out.println("13. Applications for a Company");
        System.out.println("14. Search Student by Name");

    }

    private static void addStudent(Scanner sc) {

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Department: ");
        String department = sc.nextLine();

        double cgpa = readDouble(sc, "CGPA: ");

        System.out.print("Phone: ");
        String phone = sc.nextLine();

        StudentDAO.addStudent(name, email, department, cgpa, phone);
    }

    private static void updateCgpa(Scanner sc) {

        int id = readInt(sc, "Student ID: ");
        double cgpa = readDouble(sc, "New CGPA: ");

        StudentDAO.updateCgpa(id, cgpa);
    }

    private static void deleteStudent(Scanner sc) {

        int id = readInt(sc, "Student ID: ");

        StudentDAO.deleteStudent(id);
    }

    private static void addCompany(Scanner sc) {

        System.out.print("Company Name: ");
        String companyName = sc.nextLine();

        System.out.print("Role: ");
        String role = sc.nextLine();

        double minCgpa = readDouble(sc, "Minimum CGPA: ");

        double packageAmount = readDouble(sc, "Package: ");

        System.out.print("Location: ");
        String location = sc.nextLine();

        CompanyDAO.addCompany(companyName, role, minCgpa, packageAmount, location);
    }

    private static void deleteCompany(Scanner sc) {

        int id = readInt(sc, "Company ID: ");

        CompanyDAO.deleteCompany(id);
    }

    private static void applyForCompany(Scanner sc) {

        int studentId = readInt(sc, "Student ID: ");

        int companyId = readInt(sc, "Company ID: ");

        ApplicationDAO.apply(studentId, companyId);
    }

    private static void applicationsForCompany(Scanner sc) {

        System.out.print("Company Name: ");

        String companyName = sc.nextLine();

        ReportDAO.applicationsForCompany(companyName);
    }

    private static void searchStudentByName(Scanner sc) {

        System.out.print("Name (or part of it): ");

        String name = sc.nextLine();

        ReportDAO.searchStudentByName(name);
    }

    private static int readInt(Scanner sc, String prompt) {

        while (true) {

            System.out.print(prompt);

            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(Scanner sc, String prompt) {

        while (true) {

            System.out.print(prompt);

            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}