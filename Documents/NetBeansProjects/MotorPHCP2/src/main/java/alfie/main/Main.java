/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package alfie.main;

import javax.swing.*;
import alfie.view.MainMenu;

/**
 *
 * @author Alfie
 */
public class Main {
    public static void main(String[] args) {
       SwingUtilities.invokeLater(() -> {
           MainMenu mainMenu = new MainMenu();
           mainMenu.setVisible(true);
       });
    }
    
}
