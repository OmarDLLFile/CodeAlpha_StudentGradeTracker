import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainFrame extends JFrame {

    private StudentManager manager;

    private JTextField idField;
    private JTextField nameField;
    private JTextField gradeField;

    private JTable table;
    private DefaultTableModel tableModel;

    private JLabel averageLabel;
    private JLabel highestLabel;
    private JLabel lowestLabel;

    public MainFrame() {

        manager = new StudentManager();

        setTitle("Student Grade Tracker");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initializeComponents();

        setVisible(true);
    }

    private void initializeComponents() {

        setLayout(new BorderLayout());

        // ==========================
        // Input Panel
        // ==========================

        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        inputPanel.add(new JLabel("Student ID:"));
        idField = new JTextField();
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Student Grade:"));
        gradeField = new JTextField();
        inputPanel.add(gradeField);

        JButton addButton = new JButton("Add Student");
        inputPanel.add(addButton);

        JButton deleteButton = new JButton("Delete Student");
        inputPanel.add(deleteButton);

        add(inputPanel, BorderLayout.NORTH);

        // ==========================
        // Table
        // ==========================

        tableModel = new DefaultTableModel();
        tableModel.addColumn("ID");
        tableModel.addColumn("Name");
        tableModel.addColumn("Grade");

        table = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        // ==========================
        // Bottom Panel
        // ==========================

        JPanel bottomPanel = new JPanel();

        JButton statsButton = new JButton("Calculate Statistics");

        averageLabel = new JLabel("Average: 0");
        highestLabel = new JLabel("Highest: 0");
        lowestLabel = new JLabel("Lowest: 0");

        bottomPanel.add(statsButton);
        bottomPanel.add(averageLabel);
        bottomPanel.add(highestLabel);
        bottomPanel.add(lowestLabel);

        add(bottomPanel, BorderLayout.SOUTH);

        // ==========================
        // Events
        // ==========================

        addButton.addActionListener(e -> addStudent());

        deleteButton.addActionListener(e -> deleteStudent());

        statsButton.addActionListener(e -> calculateStatistics());
    }

    private void addStudent() {

        try {

            int id = Integer.parseInt(idField.getText());

            String name = nameField.getText();

            double grade = Double.parseDouble(gradeField.getText());

            Student student = new Student(id, name, grade);

            manager.addStudent(student);

            tableModel.addRow(new Object[]{
                    student.getId(),
                    student.getName(),
                    student.getGrade()
            });

            clearFields();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Input!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void deleteStudent() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Select a student first."
            );

            return;
        }

        manager.getStudents().remove(selectedRow);

        tableModel.removeRow(selectedRow);
    }

    private void calculateStatistics() {

        if (manager.getStudents().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "No students available."
            );

            return;
        }

        averageLabel.setText(
                String.format("Average: %.2f",
                        manager.getAverageGrade())
        );

        highestLabel.setText(
                String.format("Highest: %.2f",
                        manager.getHighestGrade())
        );

        lowestLabel.setText(
                String.format("Lowest: %.2f",
                        manager.getLowestGrade())
        );
    }

    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        gradeField.setText("");
    }
}