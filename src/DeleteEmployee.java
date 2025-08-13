import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class DeleteEmployee extends JFrame {

    private JTextField idField;
    private DefaultTableModel model;
    private int selectedEmployeeId = -1; // Track ID of employee found

    public DeleteEmployee() {
        setTitle("Delete Employee");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Heading label
        JLabel heading = new JLabel("Delete Employee", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        heading.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(heading, BorderLayout.NORTH);

        // Input panel for ID and Submit button
        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Enter Employee ID:"));
        idField = new JTextField(10);
        inputPanel.add(idField);

        JButton submitBtn = new JButton("Submit");
        inputPanel.add(submitBtn);
        add(inputPanel, BorderLayout.PAGE_START);

        // Table model
        model = new DefaultTableModel();
        JTable table = new JTable(model);

        // Add columns
        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Salary");
        model.addColumn("Department");
        model.addColumn("Position");

        // Scroll Pane for table
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Bottom buttons panel
        JPanel bottomPanel = new JPanel(new BorderLayout());

        // Back button on left
        JButton backBtn = new JButton("Back");
        backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new Home();
                dispose();
            }
        });
        JPanel backPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        backPanel.add(backBtn);

        // Confirm Deboard button on right
        JButton deleteBtn = new JButton("Confirm Deboard");
        deleteBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteEmployee();
            }
        });
        JPanel deletePanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        deletePanel.add(deleteBtn);

        bottomPanel.add(backPanel, BorderLayout.WEST);
        bottomPanel.add(deletePanel, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);

        // Submit button action
        submitBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                fetchEmployee();
            }
        });

        setVisible(true);
    }

    // Fetch employee details
    private void fetchEmployee() {
        model.setRowCount(0);
        selectedEmployeeId = -1;

        String empIdStr = idField.getText().trim();
        if (empIdStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Employee ID");
            return;
        }

        try {
            int empId = Integer.parseInt(empIdStr);

            try (Connection conn = ConnectionDB.getConnection()) {
                String query = "SELECT * FROM employee WHERE id = ?";
                PreparedStatement pstmt = conn.prepareStatement(query);
                pstmt.setInt(1, empId);
                ResultSet rs = pstmt.executeQuery();

                if (rs.next()) {
                    selectedEmployeeId = empId;
                    model.addRow(new Object[]{
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getDouble("salary"),
                            rs.getString("department"),
                            rs.getString("position")
                    });
                } else {
                    JOptionPane.showMessageDialog(this, "No employee found with ID: " + empId);
                }
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID format. Please enter a number.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error fetching data from database.");
            ex.printStackTrace();
        }
    }

    // Delete employee from DB
    private void deleteEmployee() {
        if (selectedEmployeeId == -1) {
            JOptionPane.showMessageDialog(this, "Please search for an employee first.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete Employee ID: " + selectedEmployeeId + "?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection conn = ConnectionDB.getConnection()) {
                String query = "DELETE FROM employee WHERE id = ?";
                PreparedStatement pstmt = conn.prepareStatement(query);
                pstmt.setInt(1, selectedEmployeeId);

                int rowsDeleted = pstmt.executeUpdate();
                if (rowsDeleted > 0) {
                    JOptionPane.showMessageDialog(this, "Employee Deleted Successfully!");
                    model.setRowCount(0); // Clear table
                    idField.setText("");
                    selectedEmployeeId = -1;
                } else {
                    JOptionPane.showMessageDialog(this, "Error: Employee not deleted.");
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Database error occurred.");
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new DeleteEmployee();
    }
}
