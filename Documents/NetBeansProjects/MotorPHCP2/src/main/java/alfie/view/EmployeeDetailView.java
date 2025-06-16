/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Alfie
 */

package alfie.view;

import alfie.model.Employee;
import javax.swing.*;
import java.awt.*;

public class EmployeeDetailView extends JDialog {

    public EmployeeDetailView(JFrame parent, Employee emp) {
        super(parent, "Employee Full Details", true); // true = modal

        setLayout(new BorderLayout(10, 10));
        JPanel contentPanel = new JPanel(new GridLayout(0, 2, 10, 5));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        addLabel(contentPanel, "Employee Number:", emp.getEmployeeNumber());
        addLabel(contentPanel, "Name:", emp.getLastName() + ", " + emp.getFirstName());
        addLabel(contentPanel, "Birth Date:", emp.getBirthDay());
        addLabel(contentPanel, "Address:", emp.getAddress());
        addLabel(contentPanel, "Phone Number:", emp.getPhoneNumber());
        addLabel(contentPanel, "SSS Number:", emp.getSssNumber());
        addLabel(contentPanel, "PhilHealth Number:", emp.getPhilHealthNumber());
        addLabel(contentPanel, "TIN:", emp.getTin());
        addLabel(contentPanel, "Pag-IBIG Number:", emp.getPagIbigNumber());
        addLabel(contentPanel, "Status:", emp.getStatus());
        addLabel(contentPanel, "Position:", emp.getPosition());
        addLabel(contentPanel, "Immediate Supervisor:", emp.getImmidiateSupervision());
        addLabel(contentPanel, "Basic Salary:", emp.getBasicSalary());
        addLabel(contentPanel, "Rice Subsidy:", emp.getRiceSubsidy());
        addLabel(contentPanel, "Phone Allowance:", emp.getPhoneAllowance());
        addLabel(contentPanel, "Clothing Allowance:", emp.getClothingAllowance());
        addLabel(contentPanel, "Gross Semi-monthly Rate:", emp.getGrossRate());
        addLabel(contentPanel, "Monthly Rate:", emp.getMonthlyRate());

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(closeButton);

        add(contentPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setSize(500, 600);
        setLocationRelativeTo(parent);
    }

    private void addLabel(JPanel panel, String label, String value) {
        panel.add(new JLabel(label));
        panel.add(new JLabel(value));
    }
}
