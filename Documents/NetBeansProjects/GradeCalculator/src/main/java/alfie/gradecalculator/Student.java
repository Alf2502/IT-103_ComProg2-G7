/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package alfie.gradecalculator;

/**
 *
 * @author Alfie
 */
public class Student {
//attributes
    private String studentNumber;
    private String studentName;
    private float milestone1;
    private float milestone2;
    private float terminalAssessment;
    private float totalGrade;

//getter and setter methods
//getter methods
    public String getStudentNumber() {
        return studentNumber;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getMS1() {
        return String.valueOf(milestone1);
    }

    public String getMS2() {
        return String.valueOf(milestone2);
    }

    public String getTA() {
        return String.valueOf(terminalAssessment);
    }

    public String getAveGrade() {
        return String.valueOf(totalGrade);
    }

//setter methods
    public void setStudentNumber(String studNumber) {
        studentNumber = studNumber;
    }

    public void setStudentName(String studName) {
        studentName = studName;
    }

    public void setMS1(float q1) {
        milestone1 = q1;
    }

    public void setMS2(float q2) {
        milestone2 = q2;
    }

    public void setTA(float q3) {
        terminalAssessment = q3;
    }

//methods
    public float computeAverage() {
        totalGrade = (milestone1 + milestone2 + terminalAssessment);
    return totalGrade;
    }
}