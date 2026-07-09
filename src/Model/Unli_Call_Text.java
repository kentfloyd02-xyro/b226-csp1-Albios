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
public class Unli_Call_Text {
    public static void unli_Call_TextPromo() {
        while (true) {
            clearScreen();
            System.out.println("---UNLI CALL & TEXT PROMOS---");
            System.out.println("    [1] 3days for ₱99");
            System.out.println("    [2] 7days for ₱149");
            System.out.println("    [3] 30days for ₱299");
            System.out.println("    [4] Back");

            try {
                System.out.print("Enter choice: ");
                int unli_Call_TextPromo = scanner.nextInt();

                switch (unli_Call_TextPromo) {
                    case 1:
                        subcriptionConfirmation("3-Day UNLI CALL & TEXT Promo", 99, 3);
                        break;
                    case 2:
                        subcriptionConfirmation("7-Day UNLI CALL & TEXT Promo", 149, 7);
                        break;
                    case 3:
                        subcriptionConfirmation("30-Day UNLI CALL & TEXT Promo", 299, 30);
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
