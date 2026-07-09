/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;
import static Control.CheckingBal.loadBalance;
import static Control.ClearScreen.clearScreen;
import static Control.ConfirOfExit.wannaRegAgain;
import static Control.Exit.exitProgram;
import static Control.Scan.scanner;

/**
 *
 * @author ktagls
 */
public class SubcriptionConfirm {
     public static void subcriptionConfirmation(String promo, int price, int day) {
        while (true) {
            clearScreen();
            System.out.println("-> Get " + promo + " good for" + day + " Day(s) for only P" + price + " <-");
            System.out.println("    [1] Subcribe");
            System.out.println("    [2] Back");
            System.out.println("    [3] Exit");
            try {
                System.out.print("Enter a choice: ");
                int subcriptionConfirmation = scanner.nextInt();

                switch (subcriptionConfirmation) {
                    case 1:
                        if (loadBalance >= price) {
                            loadBalance -= price;
                            System.out.println("\nSubscription Successful!");
                            System.out.println("Promo: " + promo);
                            System.out.println("Remaining Balance: P" + loadBalance);
                        } else {
                            System.out.println("Insufficient Load Balance!");
                        }
                        wannaRegAgain();
                        break;

                    case 2:
                        return;

                    case 3:
                        exitProgram();
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }
            } catch (Exception e) {
                System.out.println("Invalid Input! Please enter numeric only!. Exception occur: " + e.getMessage());
                scanner.nextLine();
            }
        }
    }
}
