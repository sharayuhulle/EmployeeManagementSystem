import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddEmployee extends JFrame {

    private JTextField nameField, salaryField, departmentField, positionField;

    public AddEmployee() {
        setTitle("Onboard New Employee");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Heading label
        JLabel heading = new JLabel("Onboard New Employee", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        heading.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(heading, BorderLayout.NORTH);

        // Input panel
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        formPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Salary:"));
        salaryField = new JTextField();
        formPanel.add(salaryField);

        formPanel.add(new JLabel("Department:"));
        departmentField = new JTextField();
        formPanel.add(departmentField);

        formPanel.add(new JLabel("Position:"));
        positionField = new JTextField();
        formPanel.add(positionField);

        add(formPanel, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton onboardBtn = new JButton("Onboard");
        buttonPanel.add(onboardBtn);

        // Back Button
        JButton backBtn = new JButton("Back");
        backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new Home();
                dispose(); // close current window
            }
        });

        JPanel bottomPanel = new JPanel(new BorderLayout());
        JPanel backPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        backPanel.add(backBtn);
        bottomPanel.add(backPanel, BorderLayout.WEST);
        bottomPanel.add(buttonPanel, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);

        // Onboard button action
        onboardBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addEmployeeToDatabase();
            }
        });

        setVisible(true);
    }

    // Method to insert new employee into DB
    private void addEmployeeToDatabase() {
        String name = nameField.getText().trim();
        String salaryStr = salaryField.getText().trim();
        String department = departmentField.getText().trim();
        String position = positionField.getText().trim();

        if (name.isEmpty() || salaryStr.isEmpty() || department.isEmpty() || position.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        try {
            double salary = Double.parseDouble(salaryStr);

            try (Connection conn = ConnectionDB.getConnection()) {
                String query = "INSERT INTO employee (name, salary, department, position) VALUES (?, ?, ?, ?)";
                PreparedStatement pstmt = conn.prepareStatement(query);
                pstmt.setString(1, name);
                pstmt.setDouble(2, salary);
                pstmt.setString(3, department);
                pstmt.setString(4, position);

                int rowsInserted = pstmt.executeUpdate();
                if (rowsInserted > 0) {
                    JOptionPane.showMessageDialog(this, "Onboarding Successful!");
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(this, "Error: Employee not added.");
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Database error occurred.");
                ex.printStackTrace();
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid salary. Please enter a number.");
        }
    }

    // Clear input fields
    private void clearFields() {
        nameField.setText("");
        salaryField.setText("");
        departmentField.setText("");
        positionField.setText("");
    }

    public static void main(String[] args) {
        new AddEmployee();
    }
}
