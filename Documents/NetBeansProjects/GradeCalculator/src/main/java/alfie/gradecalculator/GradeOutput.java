/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package alfie.gradecalculator;

/**
 *
 * @author Alfie
 */
import javax.swing.*;
import java.awt.event.*;
import javax.swing.SpringLayout;


public class GradeOutput extends JFrame {
// Declare private variables for the Swing components
    private final JLabel lblStudentName, lblStudentNo, lblMS1, lblMS2, lblTA, lblTotalGrade;
    private final JTextField txtStudentName, txtStudentNo, txtMS1, txtMS2, txtTA, txtTotalGrade;
    private final JButton closeButton;


    public GradeOutput(Student stud) {
// Set up the frame
    super("Grade Output");
    setSize(450, 250);


// Compute Average
    stud.computeAverage();


// Create the components
// Create labels
    lblStudentName = new JLabel("Student Name:");
    lblStudentNo = new JLabel("Student No:");
    lblMS1 = new JLabel("Milestone 1:");
    lblMS2 = new JLabel("Milestone 2:");
    lblTA = new JLabel("Terminal Assessment:");
    lblTotalGrade = new JLabel("Total Grade:");

// Create Student Name textfield
    txtStudentName = new JTextField(30);
    txtStudentName.setEnabled(false);
    txtStudentName.setText(stud.getStudentName());

// Create Student Number textfield
    txtStudentNo = new JTextField(30);
    txtStudentNo.setEnabled(false);
    txtStudentNo.setText(stud.getStudentNumber());

// Create Quiz 1 textfield
    txtMS1 = new JTextField(10);
    txtMS1.setEnabled(false);
    txtMS1.setText(stud.getMS1());

// Create Quiz 2 textfield
    txtMS2 = new JTextField(10);
    txtMS2.setEnabled(false);
    txtMS2.setText(stud.getMS2());

// Create Quiz 3 textfield
    txtTA = new JTextField(10);
    txtTA.setEnabled(false);
    txtTA.setText(stud.getTA());

// Create Average Grade textfield
    txtTotalGrade = new JTextField(10);
    txtTotalGrade.setEnabled(false);
    txtTotalGrade.setText(stud.getAveGrade());

// Create Close button
    closeButton = new JButton("Close");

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
    panel.add(lblTotalGrade);
    panel.add(txtTotalGrade);
    panel.add(closeButton);

// Put constraint on components
// Set label position: left
    layout.putConstraint(SpringLayout.WEST, lblStudentName, 6, SpringLayout.WEST, panel);
    layout.putConstraint(SpringLayout.WEST, lblStudentNo, 6, SpringLayout.WEST, panel);
    layout.putConstraint(SpringLayout.WEST, lblMS1, 6, SpringLayout.WEST, panel);
    layout.putConstraint(SpringLayout.WEST, lblMS2, 6, SpringLayout.WEST, panel);
    layout.putConstraint(SpringLayout.WEST, lblTA, 6, SpringLayout.WEST, panel);
    layout.putConstraint(SpringLayout.WEST, lblTotalGrade, 6, SpringLayout.WEST, panel);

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
    layout.putConstraint(SpringLayout.NORTH, lblTotalGrade, 10, SpringLayout.SOUTH, lblTA);
    layout.putConstraint(SpringLayout.NORTH, txtTotalGrade, 6, SpringLayout.SOUTH, txtTA);

// Set textfield position: right
    layout.putConstraint(SpringLayout.WEST, txtStudentName, 6, SpringLayout.EAST, lblStudentName);
    layout.putConstraint(SpringLayout.WEST, txtStudentNo, 24, SpringLayout.EAST, lblStudentNo);
    layout.putConstraint(SpringLayout.WEST, txtMS1, 150, SpringLayout.WEST, lblMS1);
    layout.putConstraint(SpringLayout.WEST, txtMS2, 150, SpringLayout.WEST, lblMS2);
    layout.putConstraint(SpringLayout.WEST, txtTA, 150, SpringLayout.WEST, lblTA);
    layout.putConstraint(SpringLayout.WEST, txtTotalGrade, 150, SpringLayout.WEST, lblTotalGrade);

// Set button position
    layout.putConstraint(SpringLayout.NORTH, closeButton, 6, SpringLayout.SOUTH, txtTotalGrade);
    layout.putConstraint(SpringLayout.HORIZONTAL_CENTER, closeButton, 0, SpringLayout.HORIZONTAL_CENTER, panel);


//Add panel to frame
    add(panel);


// Add an ActionListener to the button
    closeButton.addActionListener((ActionEvent e) -> {
        dispose();
    });
    }
}