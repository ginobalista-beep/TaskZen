import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;


public class TaskZen extends JFrame {

    // Components
    private JTextField taskField;
    private JTextField dateField;
    private JComboBox<String> priorityBox;
    private JTable table;
    private DefaultTableModel model;

    public TaskZen() {
        setTitle("TaskZen - Task Manager");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // ===== TOP INPUT PANEL =====
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));

        inputPanel.add(new JLabel("Task Name:"));
        taskField = new JTextField();
        inputPanel.add(taskField);

        inputPanel.add(new JLabel("Deadline:"));
        dateField = new JTextField();
        inputPanel.add(dateField);

        inputPanel.add(new JLabel("Priority:"));
        priorityBox = new JComboBox<>(new String[]{"High", "Medium", "Low"});
        inputPanel.add(priorityBox);

        JButton addBtn = new JButton("Add Task");
        JButton clearBtn = new JButton("Clear");

        inputPanel.add(addBtn);
        inputPanel.add(clearBtn);

        panel.add(inputPanel, BorderLayout.NORTH);

        // ===== TABLE =====
        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{"Task", "Deadline", "Priority", "Status"});

        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        // ===== BUTTON PANEL =====
        JPanel buttonPanel = new JPanel();

        JButton doneBtn = new JButton("Mark as Done");
        JButton deleteBtn = new JButton("Delete Task");

        buttonPanel.add(doneBtn);
        buttonPanel.add(deleteBtn);

        panel.add(buttonPanel, BorderLayout.SOUTH);

        add(panel);

        // ===== ACTIONS =====

        // Add Task
        addBtn.addActionListener(e -> {
            String task = taskField.getText();
            String date = dateField.getText();
            String priority = priorityBox.getSelectedItem().toString();

            if (task.isEmpty() || date.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!");
            } else {
                model.addRow(new Object[]{task, date, priority, "Pending"});
                taskField.setText("");
                dateField.setText("");
            }
        });

        // Clear fields
        clearBtn.addActionListener(e -> {
            taskField.setText("");
            dateField.setText("");
        });

        // Mark as Done
        doneBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                model.setValueAt("Done", row, 3);
            } else {
                JOptionPane.showMessageDialog(this, "Select a task first!");
            }
        });

        // Delete Task
        deleteBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                model.removeRow(row);
            } else {
                JOptionPane.showMessageDialog(this, "Select a task first!");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TaskZen().setVisible(true);
        });
    }
}