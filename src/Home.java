import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Home extends JFrame {

    public Home() {
        // Set title and basic properties
        setTitle("Employee Management System");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window
        setLayout(new BorderLayout());

        // Heading label
        JLabel heading = new JLabel("Employee Management System", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        heading.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));
        add(heading, BorderLayout.NORTH);

        // Center panel with smaller buttons
        JPanel centerPanel = new JPanel(new GridBagLayout()); // To center the buttons
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = GridBagConstraints.RELATIVE;
        gbc.insets = new Insets(5, 0, 5, 0);

        // Create button panel with fixed size
        Dimension btnSize = new Dimension(180, 35);

        JButton viewAllBtn = new JButton("View All Employees");
        viewAllBtn.setPreferredSize(btnSize);

        JButton viewBtn = new JButton("View Employee");
        viewBtn.setPreferredSize(btnSize);

        JButton addBtn = new JButton("Add Employee");
        addBtn.setPreferredSize(btnSize);

        JButton deleteBtn = new JButton("Delete Employee");
        deleteBtn.setPreferredSize(btnSize);

        JButton updateBtn = new JButton("Update Employee");
        updateBtn.setPreferredSize(btnSize);

        // Button logic (unchanged)
        viewAllBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new DisplayAll();
                dispose();
            }
        });

        viewBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new SingleEmployee();
                dispose();
            }
        });

        addBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new AddEmployee();
                dispose();
            }
        });

        deleteBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new DeleteEmployee();
                dispose();
            }
        });

        updateBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new UpdateEmployee();
                dispose();
            }
        });

        // Add buttons to center panel
        centerPanel.add(viewAllBtn, gbc);
        centerPanel.add(viewBtn, gbc);
        centerPanel.add(addBtn, gbc);
        centerPanel.add(deleteBtn, gbc);
        centerPanel.add(updateBtn, gbc);

        // Add panel to frame
        add(centerPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args) {
        new Home();
    }
}
