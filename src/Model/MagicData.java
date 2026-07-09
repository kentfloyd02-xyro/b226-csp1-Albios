/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
import static Control.SubcriptionConfirm.subcriptionConfirmation;
import static Control.ClearScreen.clearScreen;
import static View.Main.mainMenu;
import static Control.Scan.scanner;

/**
 *
 * @author ktagl
 */
public class MagicData {
    public static void magicData() {
        while (true) {
            clearScreen();
            System.out.println("---MAGIC DATA PROMOS---");
            System.out.println("    [1] 3days for P75");
            System.out.println("    [2] 7days for P149");
            System.out.println("    [3] 30days for P299");
            System.out.println("    [4] Back");

            try {
                System.out.print("Enter choice: ");
                int magicData = scanner.nextInt();

                switch (magicData) {
                    case 1:
                        subcriptionConfirmation("3-Day MAGIC DATA Promo", 75, 3);
                        break;
                    case 2:
                        subcriptionConfirmation("7-Day MAGIC DATA Promo", 149, 7);
                        break;
                    case 3:
                        subcriptionConfirmation("30-Day MAGIC DATA Promo", 299, 30);
                        break;
                    case 4:
                        mainMenu();
                        break;
                    default:
                        System.out.println("Invalid Choices");
                }
            } catch (Exception e) {
                System.out.println("Invalid Input! Please enter numeric only!. Exception occur: " + e.getMessage());
                scanner.nextLine();
            }
        }
    }
}
