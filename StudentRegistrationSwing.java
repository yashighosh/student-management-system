import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class StudentRegistrationSwing extends JFrame {

    // JDBC variables
    private Connection con;
    private Statement stmt;

    // Swing components
    private JTextField txtId, txtName, txtAge, txtDept;
    private JTextArea displayArea;
    private JButton btnInsert, btnUpdate, btnView;

    public StudentRegistrationSwing() {
        // Initialize the GUI
        setTitle("Student Registration");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top panel for form inputs
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Student Details"));

        formPanel.add(new JLabel("Student ID:"));
        txtId = new JTextField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Age:"));
        txtAge = new JTextField();
        formPanel.add(txtAge);

        formPanel.add(new JLabel("Department:"));
        txtDept = new JTextField();
        formPanel.add(txtDept);

        add(formPanel, BorderLayout.NORTH);

        // Middle panel for buttons
        JPanel buttonPanel = new JPanel();
        btnInsert = new JButton("Insert");
        btnUpdate = new JButton("Update");
        btnView = new JButton("View All");

        buttonPanel.add(btnInsert);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnView);

        add(buttonPanel, BorderLayout.CENTER);

        // Bottom panel for display
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        add(new JScrollPane(displayArea), BorderLayout.SOUTH);

        // Initialize DB
        initDB();

        // Add action listeners
        btnInsert.addActionListener(e -> insertStudent());
        btnUpdate.addActionListener(e -> updateStudent());
        btnView.addActionListener(e -> viewStudents());
    }

    private void initDB() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/al2stud", "root", "Yashi@2005");
            stmt = con.createStatement();

            // Create table if not exists
            String createTable = "CREATE TABLE IF NOT EXISTS Students ("
                    + "student_id INT PRIMARY KEY,"
                    + "name VARCHAR(50),"
                    + "age INT,"
                    + "department VARCHAR(30))";
            stmt.executeUpdate(createTable);

            displayArea.append("Database connected and table ready.\n");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage());
        }
    }

    private void insertStudent() {
        try {
            int id = Integer.parseInt(txtId.getText());
            String name = txtName.getText();
            int age = Integer.parseInt(txtAge.getText());
            String dept = txtDept.getText();

            String insert = "INSERT INTO Students VALUES (" + id + ", '" + name + "', " + age + ", '" + dept + "')";
            stmt.executeUpdate(insert);

            displayArea.append("Inserted student: " + id + " | " + name + " | " + age + " | " + dept + "\n");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Insert Error: " + ex.getMessage());
        }
    }

    private void updateStudent() {
        try {
            int id = Integer.parseInt(txtId.getText());
            int age = Integer.parseInt(txtAge.getText());

            String update = "UPDATE Students SET age=" + age + " WHERE student_id=" + id;
            int rows = stmt.executeUpdate(update);

            if (rows > 0) {
                displayArea.append("Updated age for Student ID: " + id + "\n");
            } else {
                displayArea.append("No student found with ID: " + id + "\n");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Update Error: " + ex.getMessage());
        }
    }

    private void viewStudents() {
        try {
            ResultSet rs = stmt.executeQuery("SELECT * FROM Students");
            displayArea.append("\n--- Student Records ---\n");
            while (rs.next()) {
                int id = rs.getInt("student_id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                String dept = rs.getString("department");
                displayArea.append(id + " | " + name + " | " + age + " | " + dept + "\n");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "View Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentRegistrationSwing().setVisible(true));
    }
}