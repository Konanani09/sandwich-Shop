/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package JSandwich;

/**
 *
 * @author 23000807
 */
import javax.swing.JFrame;

public class sandwichShop {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Joyful Sandwich");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 600);
        frame.setContentPane(new JSandwich1());
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}