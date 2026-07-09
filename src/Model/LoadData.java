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
public class LoadData {
    public static void loadData() {
        while (true) {
            clearScreen();
            System.out.println("---LOAD DATA PROMOS---");
            System.out.println("    [1] 3days for ₱20");
            System.out.println("    [2] 7days for ₱50");
            System.out.println("    [3] 15days for ₱99");
            System.out.println("    [4] 30days for ₱199");
            System.out.println("    [5] Back");

            try {
                System.out.print("Enter choice: ");
                int loadData = scanner.nextInt();

                switch (loadData) {
                    case 1:
                        subcriptionConfirmation("3-Day LOAD DATA Promo", 20, 3);
                        break;
                    case 2:
                        subcriptionConfirmation("7-Day LOAD DATA Promo", 50, 7);
                        break;
                    case 3:
                        subcriptionConfirmation("15-Day LOAD DATA Promo", 99, 15);
                        break;
                    case 4:
                        subcriptionConfirmation("30-Day LOAD DATA Promo", 199, 30);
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
