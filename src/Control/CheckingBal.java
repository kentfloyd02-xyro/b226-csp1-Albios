/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;
import static View.Main.mainMenu;

/**
 *
 * @author ktagl
 */
public class CheckingBal {
    public static double loadBalance = 1000.0;
     public static void checkBalance() {
        System.out.println("\nCurrent Load Balance: P\n" + loadBalance);
        mainMenu();
    }
}
