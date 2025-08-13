import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateEmployee extends JFrame {
    private JTextField idField, nameField, salaryField, departmentField, positionField;
    private JButton submitBtn, updateBtn, backBtn;

    public UpdateEmployee() {
        setTitle("Update Employee Details");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Heading
        JLabel heading = new JLabel("Update Employee Details", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 18));
        heading.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));
        add(heading, BorderLayout.NORTH);

        // Center panel for form
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;

        Dimension fieldSize = new Dimension(200, 25);
        Dimension btnSize = new Dimension(100, 25);

        // ID Input
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Enter Employee ID:"), gbc);

        gbc.gridx = 1;
        idField = new JTextField();
        idField.setPreferredSize(fieldSize);
        formPanel.add(idField, gbc);

        gbc.gridx = 2;
        submitBtn = new JButton("Submit");
        submitBtn.setPreferredSize(btnSize);
        formPanel.add(submitBtn, gbc);

        // Name
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Name:"), gbc);

        gbc.gridx = 1;
        nameField = new JTextField();
        nameField.setPreferredSize(fieldSize);
        nameField.setEnabled(false);
        formPanel.add(nameField, gbc);

        // Salary
        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Salary:"), gbc);

        gbc.gridx = 1;
        salaryField = new JTextField();
        salaryField.setPreferredSize(fieldSize);
        salaryField.setEnabled(false);
        formPanel.add(salaryField, gbc);

        // Department
        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("Department:"), gbc);

        gbc.gridx = 1;
        departmentField = new JTextField();
        departmentField.setPreferredSize(fieldSize);
        departmentField.setEnabled(false);
        formPanel.add(departmentField, gbc);

        // Position
        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(new JLabel("Position:"), gbc);

        gbc.gridx = 1;
        positionField = new JTextField();
        positionField.setPreferredSize(fieldSize);
        positionField.setEnabled(false);
        formPanel.add(positionField, gbc);

        add(formPanel, BorderLayout.CENTER);

        // Bottom panel for buttons
        JPanel bottomPanel = new JPanel(new BorderLayout());

        backBtn = new JButton("Back");
        bottomPanel.add(backBtn, BorderLayout.WEST);

        updateBtn = new JButton("Update");
        updateBtn.setPreferredSize(btnSize);
        updateBtn.setEnabled(false);
        bottomPanel.add(updateBtn, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);

        // Submit action
        submitBtn.addActionListener(e -> fetchEmployee());

        // Update action
        updateBtn.addActionListener(e -> updateEmployee());

        // Back action
        backBtn.addActionListener(e -> {
            new Home();
            dispose();
        });

        setVisible(true);
    }

    private void fetchEmployee() {
        int id;
        try {
            id = Integer.parseInt(idField.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid ID!");
            return;
        }

        try (Connection con = ConnectionDB.getConnection()) {
            String query = "SELECT * FROM employee WHERE id = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                nameField.setText(rs.getString("name"));
                salaryField.setText(String.valueOf(rs.getDouble("salary")));
                departmentField.setText(rs.getString("department"));
                positionField.setText(rs.getString("position"));

                // Enable editing for other fields
                nameField.setEnabled(true);
                salaryField.setEnabled(true);
                departmentField.setEnabled(true);
                positionField.setEnabled(true);
                updateBtn.setEnabled(true);

            } else {
                JOptionPane.showMessageDialog(this, "Employee not found!");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error!");
        }
    }

    private void updateEmployee() {
        int id;
        try {
            id = Integer.parseInt(idField.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid ID!");
            return;
        }

        String name = nameField.getText().trim();
        double salary;
        try {
            salary = Double.parseDouble(salaryField.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid salary!");
            return;
        }
        String department = departmentField.getText().trim();
        String position = positionField.getText().trim();

        try (Connection con = ConnectionDB.getConnection()) {
            String query = "UPDATE employee SET name = ?, salary = ?, department = ?, position = ? WHERE id = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, name);
            pst.setDouble(2, salary);
            pst.setString(3, department);
            pst.setString(4, position);
            pst.setInt(5, id);

            int rows = pst.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Employee Updated Successfully!");
                resetForm();
            } else {
                JOptionPane.showMessageDialog(this, "Update Failed!");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error!");
        }
    }

    // Reset the form so it can take new ID
    private void resetForm() {
        idField.setText("");
        nameField.setText("");
        salaryField.setText("");
        departmentField.setText("");
        positionField.setText("");

        nameField.setEnabled(false);
        salaryField.setEnabled(false);
        departmentField.setEnabled(false);
        positionField.setEnabled(false);
        updateBtn.setEnabled(false);
    }
}
