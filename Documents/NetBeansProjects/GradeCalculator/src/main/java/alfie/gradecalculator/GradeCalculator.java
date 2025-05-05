/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package alfie.gradecalculator;
/**
 *
 * @author Alfie
 */
import javax.swing.*;
import java.awt.event.*;
import javax.swing.SpringLayout;


public class GradeCalculator extends JFrame {

// Declare private variables for the Swing components
    private final JLabel lblStudentName, lblStudentNo, lblMS1, lblMS2, lblTA;
    private final JTextField txtStudentName, txtStudentNo, txtMS1, txtMS2, txtTA;
    private final JButton calculateButton;


    public GradeCalculator() {
// Set up the frame
    super("Grade Calculator");
    setSize(450, 250);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

// Create the components
// Create labels and textfields
    lblStudentName = new JLabel("Student Name:");
    txtStudentName = new JTextField(30);
    lblStudentNo = new JLabel("Student No:");
    txtStudentNo = new JTextField(30);
    lblMS1 = new JLabel("Milestone 1:");
    txtMS1 = new JTextField(10);
    lblMS2 = new JLabel("Milestone 2:");
    txtMS2 = new JTextField(10);
    lblTA = new JLabel("Terminal Assessment:");
    txtTA = new JTextField(10);
    calculateButton = new JButton("Calculate");

// Define the panel to hold the components
    JPanel panel = new JPanel();
    SpringLayout layout = new SpringLayout();
    panel.setSize(300, 300);
    panel.setLayout(layout);

// Add the components to the frame
    panel.add(lblStudentName);
    panel.add(txtStudentName);
    panel.add(lblStudentNo);
    panel.add(txtStudentNo);
    panel.add(lblMS1);
    panel.add(txtMS1);
    panel.add(lblMS2);
    panel.add(txtMS2);
    panel.add(lblTA);
    panel.add(txtTA);
    panel.add(calculateButton);

// Put constraint on components
// Set label position: left
    layout.putConstraint(SpringLayout.WEST, lblStudentName, 6, SpringLayout.WEST, panel);
    layout.putConstraint(SpringLayout.WEST, lblStudentNo, 6, SpringLayout.WEST, panel);
    layout.putConstraint(SpringLayout.WEST, lblMS1, 6, SpringLayout.WEST, panel);
    layout.putConstraint(SpringLayout.WEST, lblMS2, 6, SpringLayout.WEST, panel);
    layout.putConstraint(SpringLayout.WEST, lblTA, 6, SpringLayout.WEST, panel);

// Set label and textfield position: top and bottom
    layout.putConstraint(SpringLayout.NORTH, lblStudentName, 6, SpringLayout.NORTH, panel);
    layout.putConstraint(SpringLayout.NORTH, txtStudentName, 6, SpringLayout.NORTH, panel);
    layout.putConstraint(SpringLayout.NORTH, lblStudentNo, 10, SpringLayout.SOUTH, lblStudentName);
    layout.putConstraint(SpringLayout.NORTH, txtStudentNo, 6, SpringLayout.SOUTH, txtStudentName);
    layout.putConstraint(SpringLayout.NORTH, lblMS1, 10, SpringLayout.SOUTH, lblStudentNo);
    layout.putConstraint(SpringLayout.NORTH, txtMS1, 6, SpringLayout.SOUTH, txtStudentNo);
    layout.putConstraint(SpringLayout.NORTH, lblMS2, 10, SpringLayout.SOUTH, lblMS1);
    layout.putConstraint(SpringLayout.NORTH, txtMS2, 6, SpringLayout.SOUTH, txtMS1);
    layout.putConstraint(SpringLayout.NORTH, lblTA, 10, SpringLayout.SOUTH, lblMS2);
    layout.putConstraint(SpringLayout.NORTH, txtTA, 6, SpringLayout.SOUTH, txtMS2);

// Set textfield position: right
    layout.putConstraint(SpringLayout.WEST, txtStudentName, 6, SpringLayout.EAST, lblStudentName);
    layout.putConstraint(SpringLayout.WEST, txtStudentNo, 24, SpringLayout.EAST, lblStudentNo);
    layout.putConstraint(SpringLayout.WEST, txtMS1, 150, SpringLayout.WEST, lblMS1);
    layout.putConstraint(SpringLayout.WEST, txtMS2, 150, SpringLayout.WEST, lblMS2);
    layout.putConstraint(SpringLayout.WEST, txtTA, 150, SpringLayout.WEST, lblTA);

// Set button position
    layout.putConstraint(SpringLayout.NORTH, calculateButton, 6, SpringLayout.SOUTH, txtTA);
    layout.putConstraint(SpringLayout.HORIZONTAL_CENTER, calculateButton, 0, SpringLayout.HORIZONTAL_CENTER, panel);

//Add panel to frame
    add(panel);

// Add an ActionListener to the button
    calculateButton.addActionListener((ActionEvent e) -> {
        try {
            String name = txtStudentName.getText().trim();
            String number = txtStudentNo.getText().trim();
            String ms1Str = txtMS1.getText().trim();
            String ms2Str = txtMS2.getText().trim();
            String taStr = txtTA.getText().trim();

        // Student Name validation
            if (name.isEmpty() || !name.matches("[a-zA-Z\\s]+")) {
                JOptionPane.showMessageDialog(this, "Please input the Student name", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

        // Student Number validation
            if (number.isEmpty() || !number.matches("\\d+")) {
                JOptionPane.showMessageDialog(this, "Please input a valid Student number", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

        float ms1, ms2, ta;

        // Individual parsing and error handling for each grade field
            try {
                ms1 = Float.parseFloat(ms1Str);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid numeric grade for Milestone 1", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                ms2 = Float.parseFloat(ms2Str);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid numeric grade for Milestone 2", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                ta = Float.parseFloat(taStr);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid numeric grade for Terminal Assessment", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

        // Range validation
            if (!isGradeValid(ms1, 1, 25, "Milestone 1")) return;
            if (!isGradeValid(ms2, 1, 40, "Milestone 2")) return;
            if (!isGradeValid(ta, 1, 35, "Terminal Assessment")) return;

        // Set student details
            Student stud = new Student();
            stud.setStudentName(name);
            stud.setStudentNumber(number);
            stud.setMS1(ms1);
            stud.setMS2(ms2);
            stud.setTA(ta);

        // Display results
            GradeOutput output = new GradeOutput(stud);
            output.setVisible(true);

            } catch (Exception ex) {
        // Generic fallback
            JOptionPane.showMessageDialog(this, "An unexpected error occurred.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

    setVisible(true);
    }
    
    private boolean isGradeValid(float value, int min, int max, String fieldName) {
        if (value < min || value > max) {
            JOptionPane.showMessageDialog(this, "Please enter a valid grade for " + fieldName + " (" + min + "–" + max + ")", "Input Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GradeCalculator());
        
    }
}