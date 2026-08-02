import java.sql.*;
import java.util.Scanner;

public class PlacementManagementSystem {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== PLACEMENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Add Company");
            System.out.println("4. View Companies");
            System.out.println("5. Register Placement");
            System.out.println("6. View Placement Records");
            System.out.println("7. Update Placement Status");
            System.out.println("8. Delete Student");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> addCompany();
                case 4 -> viewCompanies();
                case 5 -> registerPlacement();
                case 6 -> viewPlacements();
                case 7 -> updatePlacementStatus();
                case 8 -> deleteStudent();
                case 0 -> System.out.println("Exiting... Goodbye!");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
    }

    // ---------- STUDENT OPERATIONS ----------

    static void addStudent() {
        try (Connection con = DBConnection.getConnection()) {
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Roll Number: ");
            String roll = sc.nextLine();
            System.out.print("Branch: ");
            String branch = sc.nextLine();
            System.out.print("CGPA: ");
            double cgpa = Double.parseDouble(sc.nextLine());
            System.out.print("Email: ");
            String email = sc.nextLine();
            System.out.print("Phone: ");
            String phone = sc.nextLine();

            String sql = "INSERT INTO students (name, roll_number, branch, cgpa, email, phone) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, roll);
            ps.setString(3, branch);
            ps.setDouble(4, cgpa);
            ps.setString(5, email);
            ps.setString(6, phone);
            ps.executeUpdate();

            System.out.println("Student added successfully.");
        } catch (SQLException e) {
            System.out.println("Error adding student: " + e.getMessage());
        }
    }

    static void viewStudents() {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM students";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\nID | Name | Roll No | Branch | CGPA | Email | Phone");
            while (rs.next()) {
                System.out.println(rs.getInt("student_id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("roll_number") + " | " +
                        rs.getString("branch") + " | " +
                        rs.getDouble("cgpa") + " | " +
                        rs.getString("email") + " | " +
                        rs.getString("phone"));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching students: " + e.getMessage());
        }
    }

    static void deleteStudent() {
        try (Connection con = DBConnection.getConnection()) {
            System.out.print("Enter Student ID to delete: ");
            int id = Integer.parseInt(sc.nextLine());

            String sql = "DELETE FROM students WHERE student_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            System.out.println(rows > 0 ? "Student deleted." : "No student found with that ID.");
        } catch (SQLException e) {
            System.out.println("Error deleting student: " + e.getMessage());
        }
    }

    // ---------- COMPANY OPERATIONS ----------

    static void addCompany() {
        try (Connection con = DBConnection.getConnection()) {
            System.out.print("Company Name: ");
            String name = sc.nextLine();
            System.out.print("Job Role: ");
            String role = sc.nextLine();
            System.out.print("Package (LPA): ");
            double pkg = Double.parseDouble(sc.nextLine());
            System.out.print("Minimum CGPA: ");
            double minCgpa = Double.parseDouble(sc.nextLine());
            System.out.print("Visit Date (YYYY-MM-DD): ");
            String date = sc.nextLine();

            String sql = "INSERT INTO companies (company_name, job_role, package_lpa, min_cgpa, visit_date) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, role);
            ps.setDouble(3, pkg);
            ps.setDouble(4, minCgpa);
            ps.setDate(5, Date.valueOf(date));
            ps.executeUpdate();

            System.out.println("Company added successfully.");
        } catch (SQLException e) {
            System.out.println("Error adding company: " + e.getMessage());
        }
    }

    static void viewCompanies() {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM companies";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\nID | Company | Role | Package(LPA) | Min CGPA | Visit Date");
            while (rs.next()) {
                System.out.println(rs.getInt("company_id") + " | " +
                        rs.getString("company_name") + " | " +
                        rs.getString("job_role") + " | " +
                        rs.getDouble("package_lpa") + " | " +
                        rs.getDouble("min_cgpa") + " | " +
                        rs.getDate("visit_date"));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching companies: " + e.getMessage());
        }
    }

    // ---------- PLACEMENT OPERATIONS ----------

    static void registerPlacement() {
        try (Connection con = DBConnection.getConnection()) {
            System.out.print("Student ID: ");
            int studentId = Integer.parseInt(sc.nextLine());
            System.out.print("Company ID: ");
            int companyId = Integer.parseInt(sc.nextLine());

            String sql = "INSERT INTO placements (student_id, company_id, status, placement_date) VALUES (?, ?, 'Applied', CURDATE())";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, studentId);
            ps.setInt(2, companyId);
            ps.executeUpdate();

            System.out.println("Placement record created.");
        } catch (SQLException e) {
            System.out.println("Error registering placement: " + e.getMessage());
        }
    }

    static void viewPlacements() {
        try (Connection con = DBConnection.getConnection()) {
            String sql = """
                SELECT p.placement_id, s.name AS student_name, c.company_name,
                       p.status, p.placement_date
                FROM placements p
                JOIN students s ON p.student_id = s.student_id
                JOIN companies c ON p.company_id = c.company_id
                """;
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\nID | Student | Company | Status | Date");
            while (rs.next()) {
                System.out.println(rs.getInt("placement_id") + " | " +
                        rs.getString("student_name") + " | " +
                        rs.getString("company_name") + " | " +
                        rs.getString("status") + " | " +
                        rs.getDate("placement_date"));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching placements: " + e.getMessage());
        }
    }

    static void updatePlacementStatus() {
        try (Connection con = DBConnection.getConnection()) {
            System.out.print("Placement ID: ");
            int id = Integer.parseInt(sc.nextLine());
            System.out.print("New Status (Applied/Shortlisted/Selected/Rejected): ");
            String status = sc.nextLine();

            String sql = "UPDATE placements SET status = ? WHERE placement_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, status);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();

            System.out.println(rows > 0 ? "Status updated." : "No placement record found with that ID.");
        } catch (SQLException e) {
            System.out.println("Error updating status: " + e.getMessage());
        }
    }
}
