/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package alfie.view;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;
import alfie.model.Employee;
import alfie.util.EmployeeFileHandler;

public class EmployeeListView extends JDialog {

    private final JTable employeeTable;
    private final DefaultTableModel tableModel;
    private TableRowSorter<DefaultTableModel> sorter;
    private JTextField searchField;

    public EmployeeListView(JFrame parent) {
        super(parent, "Employee List", true); // true = modal
        setSize(900, 500);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        // Column headers
        String[] columnNames = {
            "Employee Number",
            "Last Name",
            "First Name",
            "SSS Number",
            "PhilHealth Number",
            "TIN",
            "Pag-IBIG Number"
        };

        // Non-editable model
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        employeeTable = new JTable(tableModel);
        sorter = new TableRowSorter<>(tableModel);
        employeeTable.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(employeeTable);
        add(scrollPane, BorderLayout.CENTER);
        
        JButton viewDetailsButton = new JButton("View Details");
        viewDetailsButton.setEnabled(false); // initially disabled

        viewDetailsButton.addActionListener(e -> showEmployeeDetails());

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.add(viewDetailsButton);
        add(bottomPanel, BorderLayout.SOUTH);

        // Enable button only when a row is selected
        employeeTable.getSelectionModel().addListSelectionListener(e -> {
            viewDetailsButton.setEnabled(employeeTable.getSelectedRow() != -1);
        });


        // Top panel: search + refresh
        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        searchField = new JTextField();
        JButton refreshButton = new JButton("Refresh");

        topPanel.add(new JLabel("Search: "), BorderLayout.WEST);
        topPanel.add(searchField, BorderLayout.CENTER);
        topPanel.add(refreshButton, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // Load data
        loadEmployeeData();

        // Search filter
        searchField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) { search(); }
            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) { search(); }
            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) { search(); }

            private void search() {
                String text = searchField.getText();
                if (text.trim().isEmpty()) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
                }
            }
        });

        refreshButton.addActionListener(e -> loadEmployeeData());
    }
    
    private void showEmployeeDetails() {
        int selectedRow = employeeTable.getSelectedRow();
        if (selectedRow == -1) return;

        int modelRow = employeeTable.convertRowIndexToModel(selectedRow);
        String empNumber = (String) tableModel.getValueAt(modelRow, 0);

    // Load all employees
        EmployeeFileHandler fileHandler = new EmployeeFileHandler();
        List<Employee> employees = fileHandler.readEmployees();
    
    // Find the selected employee by employee number
        Employee selectedEmp = null;
        for (Employee emp : employees) {
            if (emp.getEmployeeNumber().equals(empNumber)) {
                selectedEmp = emp;
                break;
            }
        }

        if (selectedEmp != null) {
            EmployeeDetailView dialog = new EmployeeDetailView(
                (JFrame) SwingUtilities.getWindowAncestor(this),
                selectedEmp
            );
            dialog.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Employee details not found.");
        }
    }


    private void loadEmployeeData() {
        tableModel.setRowCount(0);
        EmployeeFileHandler fileHandler = new EmployeeFileHandler();
        List<Employee> employees = fileHandler.readEmployees();

        for (Employee emp : employees) {
            Object[] row = {
                emp.getEmployeeNumber(),
                emp.getLastName(),
                emp.getFirstName(),
                emp.getSssNumber(),
                emp.getPhilHealthNumber(),
                emp.getTin(),
                emp.getPagIbigNumber()
            };
            tableModel.addRow(row);
        }
    }
}
