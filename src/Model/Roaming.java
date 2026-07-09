/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
import static Control.SubcriptionConfirm.subcriptionConfirmation;
import static View.Main.mainMenu;
import static Control.ClearScreen.clearScreen;
import static Control.Scan.scanner;
/**
 *
 * @author ktagl
 */
public class Roaming {
     public static void roamingPromo() {
        while (true) {
            clearScreen();
            System.out.println("---ROAMING PROMOS---");
            System.out.println("    [1] 1days for P299");
            System.out.println("    [2] 3days for P550");
            System.out.println("    [3] 7days for P999");
            System.out.println("    [4] Back");

            try {
                System.out.print("Enter choice: ");
                int roamingPromo = scanner.nextInt();

                switch (roamingPromo) {
                    case 1:
                        subcriptionConfirmation("1-Day ROAMING Promo", 299, 1);
                        break;
                    case 2:
                        subcriptionConfirmation("3-Day ROAMING Promo", 550, 3);
                        break;
                    case 3:
                        subcriptionConfirmation("7-Day ROAMING Promo", 999, 7);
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
