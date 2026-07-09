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
public class DataPromo {
    public static void dataPromo() {
        while (true) {
            clearScreen();
            while (true) {
                System.out.println("---DATA PROMOS---");
                System.out.println("    [1] 3days for P50");
                System.out.println("    [2] 7days for P99");
                System.out.println("    [3] 15days for P299");
                System.out.println("    [4] 30days for P499");
                System.out.println("    [5] Back");

                try {
                    System.out.print("Enter choice: ");
                    int dataPromo = scanner.nextInt();

                    switch (dataPromo) {
                        case 1:
                            subcriptionConfirmation("3-Day Data Promo", 50, 3);
                            break;
                        case 2:
                            subcriptionConfirmation("7-Day Data Promo", 99, 7);
                            break;
                        case 3:
                            subcriptionConfirmation("15-Day Data Promo", 299, 15);
                            break;
                        case 4:
                            subcriptionConfirmation("30-Day Data Promo", 499, 30);
                            break;
                        case 5:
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
}
