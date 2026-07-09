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
public class CallPromo {
    public static void callPromo() {
        while (true) {
            clearScreen();
            System.out.println("---CALL PROMOS---");
            System.out.println("    [1] 1days for P30");
            System.out.println("    [2] 7days for P99");
            System.out.println("    [3] 30days for P149");
            System.out.println("    [4] Back");

            try {
                System.out.print("Enter choice: ");
                int callPromo = scanner.nextInt();

                switch (callPromo) {
                    case 1:
                        subcriptionConfirmation("1-Day CALL Promo", 30, 1);
                        break;
                    case 2:
                        subcriptionConfirmation("7-Day CALL Promo", 99, 7);
                        break;
                    case 3:
                        subcriptionConfirmation("30-Day CALL Promo", 149, 30);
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
