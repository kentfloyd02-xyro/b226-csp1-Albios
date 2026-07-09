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
public class TextPromo {
    public static void textPromo() {
        while (true) {
            clearScreen();
            System.out.println("---TEXT PROMOS---");
            System.out.println("    [1] 1days for P20");
            System.out.println("    [2] 7days for P50");
            System.out.println("    [3] 30days for P99");
            System.out.println("    [4] Back");

            try {
                System.out.print("Enter choice: ");
                int textPromo = scanner.nextInt();

                switch (textPromo) {
                    case 1:
                        subcriptionConfirmation("1-Day TEXT Promo", 20, 1);
                        break;
                    case 2:
                        subcriptionConfirmation("7-Day TEXT Promo", 50, 7);
                        break;
                    case 3:
                        subcriptionConfirmation("30-Day TEXT Promo", 99, 30);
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
