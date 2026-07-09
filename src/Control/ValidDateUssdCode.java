/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;
import static Control.Scan.scanner;
import static View.Main.mainMenu;

/**
 *
 * @author ktagl
 */
public class ValidDateUssdCode {
    public static void validateUssdcode() {
        System.out.println("Dial *123# to access Services");
        System.out.print("Enter USSD Code: ");
        String ussdCode = scanner.nextLine();

        if (ussdCode.isEmpty() || !ussdCode.equals("*123#")) {
            System.out.println("Invalid USSD Code. Existing....");
            System.exit(0);
        }

        mainMenu();
    }
}
