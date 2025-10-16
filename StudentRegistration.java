import java.sql.*;

public class StudentRegistration {

    public static void main(String[] args) {
        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to the database
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/al2stud", "root", "Yashi@2005");

            System.out.println("Connection established");

            // Create Statement object
            Statement stmt = con.createStatement();

            // Create Students table if not exists
            String createTable = "CREATE TABLE IF NOT EXISTS Students ("
                    + "student_id INT PRIMARY KEY,"
                    + "name VARCHAR(50),"
                    + "age INT,"
                    + "department VARCHAR(30))";

            stmt.executeUpdate(createTable);
            System.out.println("Table created or already exists");

            // Insert a sample student
            String insert = "INSERT INTO Students (student_id, name, age, department) VALUES (1006, 'Yashi', 20, 'CSE')";
            stmt.executeUpdate(insert);
            System.out.println("Student inserted");

            // Update student details
            String update = "UPDATE Students SET age = 21 WHERE student_id = 1001";
            stmt.executeUpdate(update);
            System.out.println("Student updated");

            // Retrieve and display all students
            ResultSet rs = stmt.executeQuery("SELECT * FROM Students");
            System.out.println("\nStudent Records:");
            while (rs.next()) {
                int id = rs.getInt("student_id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                String dept = rs.getString("department");
                System.out.println(id + " | " + name + " | " + age + " | " + dept);
            }

            // Close connections
            rs.close();
            stmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}