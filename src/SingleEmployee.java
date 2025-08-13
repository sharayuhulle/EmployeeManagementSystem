import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class SingleEmployee extends JFrame {

    private JTextField idField;
    private DefaultTableModel model;

    public SingleEmployee() {
        setTitle("View Employee Details");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Create a top panel to hold heading + input panel
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BorderLayout());

        // Heading label
        JLabel heading = new JLabel("View Employee Details", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        heading.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        topPanel.add(heading, BorderLayout.NORTH);

        // Input panel for search
        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Enter Employee ID:"));
        idField = new JTextField(10);
        inputPanel.add(idField);

        JButton searchBtn = new JButton("Search");
        inputPanel.add(searchBtn);
        topPanel.add(inputPanel, BorderLayout.SOUTH);

        // Add combined top panel
        add(topPanel, BorderLayout.NORTH);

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

        // Back Button
        JButton backBtn = new JButton("Back");
        backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new Home();
                dispose(); // close current window
            }
        });

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPanel.add(backBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        // Search Button Action
        searchBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                fetchEmployee();
            }
        });

        setVisible(true);
    }

    // Fetch single employee details from DB
    private void fetchEmployee() {
        model.setRowCount(0); // Clear previous results

        String empId = idField.getText().trim();
        if (empId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Employee ID");
            return;
        }

        try (Connection conn = ConnectionDB.getConnection()) {
            String query = "SELECT * FROM employee WHERE id = ?";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, Integer.parseInt(empId));

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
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

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error fetching data from database.");
            ex.printStackTrace();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID format. Please enter a number.");
        }
    }

    public static void main(String[] args) {
        new SingleEmployee();
    }
}
