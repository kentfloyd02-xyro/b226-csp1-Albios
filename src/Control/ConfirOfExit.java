/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;
import static View.Main.mainMenu;
import static Control.Exit.exitProgram;
import static Control.Scan.scanner;

/**
 *
 * @author ktagl
 */
public class ConfirOfExit {
    public static void wannaRegAgain() {
        System.out.println("\nWanna Register Again?");
        System.out.println("    [1] Yes");
        System.out.println("    [2] No");
        System.out.print("Enter your choice: ");
        int wannaRegAgain = scanner.nextInt();

        switch (wannaRegAgain) {
            case 1:
                mainMenu();
                break;
            case 2:
                exitProgram();
                break;
            default:
                System.out.println("Invalid Input!");
        }
    }
}
