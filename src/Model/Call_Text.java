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
public class Call_Text {
    public static void call_textPromo() {
        while (true) {
            clearScreen();
            System.out.println("---CALL & TEXT PROMOS---");
            System.out.println("    [1] 7days for P99");
            System.out.println("    [2] 15days for P149");
            System.out.println("    [3] 30days for P299");
            System.out.println("    [4] Back");

            try {
                System.out.print("Enter choice: ");
                int call_textPromo = scanner.nextInt();

                switch (call_textPromo) {
                    case 1:
                        subcriptionConfirmation("7-Day CALL & TEXT Promo", 99, 7);
                        break;
                    case 2:
                        subcriptionConfirmation("15-Day CALL & TEXT Promo", 149, 15);
                        break;
                    case 3:
                        subcriptionConfirmation("30-Day CALL & TEXT Promo", 299, 30);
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
