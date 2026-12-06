import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StudentDAO {

    public void addStudent(String name, String email,
                           String department, double marks) throws SQLException {
        String sql = "INSERT INTO students (name, email, department, marks) "
                   + "VALUES (?, ?, ?, ?)";
        String auditSql = "INSERT INTO student_audit (student_email, action) "
                        + "VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            try (PreparedStatement ps = con.prepareStatement(
                        sql, Statement.RETURN_GENERATED_KEYS);
                 PreparedStatement audit = con.prepareStatement(auditSql)) {

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, department);
                ps.setDouble(4, marks);
                ps.executeUpdate();

                audit.setString(1, email);
                audit.setString(2, "STUDENT_CREATED");
                audit.executeUpdate();

                con.commit();
                System.out.println("Student added successfully.");
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    public void viewAllStudents() throws SQLException {
        String sql = "SELECT id, name, email, department, marks "
                   + "FROM students ORDER BY id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            printHeader();
            boolean found = false;
            while (rs.next()) {
                found = true;
                mapStudent(rs).display();
            }
            if (!found) {
                System.out.println("No student records found.");
            }
        }
    }

    public void searchStudent(int id) throws SQLException {
        String sql = "SELECT id, name, email, department, marks "
                   + "FROM students WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    printHeader();
                    mapStudent(rs).display();
                } else {
                    System.out.println("Student not found.");
                }
            }
        }
    }

    public void updateStudent(int id, String name, String email,
                              String department, double marks) throws SQLException {
        String sql = "UPDATE students SET name = ?, email = ?, "
                   + "department = ?, marks = ? WHERE id = ?";
        String auditSql = "INSERT INTO student_audit (student_email, action) "
                        + "VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            try (PreparedStatement ps = con.prepareStatement(sql);
                 PreparedStatement audit = con.prepareStatement(auditSql)) {

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, department);
                ps.setDouble(4, marks);
                ps.setInt(5, id);

                int rows = ps.executeUpdate();
                if (rows == 0) {
                    con.rollback();
                    System.out.println("Student not found.");
                    return;
                }

                audit.setString(1, email);
                audit.setString(2, "STUDENT_UPDATED");
                audit.executeUpdate();

                con.commit();
                System.out.println("Student updated successfully.");
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    public void deleteStudent(int id) throws SQLException {
        String findSql = "SELECT email FROM students WHERE id = ?";
        String deleteSql = "DELETE FROM students WHERE id = ?";
        String auditSql = "INSERT INTO student_audit (student_email, action) "
                        + "VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            try (PreparedStatement find = con.prepareStatement(findSql);
                 PreparedStatement delete = con.prepareStatement(deleteSql);
                 PreparedStatement audit = con.prepareStatement(auditSql)) {

                find.setInt(1, id);
                String email;

                try (ResultSet rs = find.executeQuery()) {
                    if (!rs.next()) {
                        con.rollback();
                        System.out.println("Student not found.");
                        return;
                    }
                    email = rs.getString("email");
                }

                delete.setInt(1, id);
                delete.executeUpdate();

                audit.setString(1, email);
                audit.setString(2, "STUDENT_DELETED");
                audit.executeUpdate();

                con.commit();
                System.out.println("Student deleted successfully.");
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    private Student mapStudent(ResultSet rs) throws SQLException {
        return new Student(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("department"),
                rs.getDouble("marks"));
    }

    private void printHeader() {
        System.out.printf("%-6s %-22s %-28s %-16s %7s%n",
                "ID", "NAME", "EMAIL", "DEPARTMENT", "MARKS");
        System.out.println("--------------------------------------------------------------------------------------");
    }
}
