/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;
import static Control.ClearScreen.clearScreen;
import static Control.ValidDateUssdCode.validateUssdcode;
import static Model.CallPromo.callPromo;
import static Model.TextPromo.textPromo;
import static Model.Call_Text.call_textPromo;
import static Model.Data_Call_Text.data_call_textCombo;
import static Model.MagicData.magicData;
import static Model.DataPromo.dataPromo;
import static Model.LoadData.loadData;
import static Model.Roaming.roamingPromo;
import static Model.UnliData.unliData;
import static Control.Exit.exitProgram;
import static Control.CheckingBal.checkBalance;
import static Control.CheckingBal.loadBalance;
import static Control.Scan.scanner;
/**
 *
 * @author ktagl
 */
public class Main {
    public static void main(String[] args) {
        validateUssdcode();

        while (true) {

            try {
               clearScreen();
                mainMenu();
            } catch (Exception e) {
                System.out.println("Invalid Input!");
                scanner.nextLine();
            }
        }
    }


    public static void mainMenu() {
        while (true) {
            System.out.println("Your Balance is: " + "P" + loadBalance);
            System.out.println("--- CHOICE A LOAD THAT YOU WANT ---");
            System.out.println("    [1] Data Promos");
            System.out.println("    [2] Call Promos");
            System.out.println("    [3] Text Promos");
            System.out.println("    [4] Call & Text Promos");
            System.out.println("    [5] Data + Call + Text Combos");
            System.out.println("    [6] Magic Data");
            System.out.println("    [7] Unli Promos");
            System.out.println("    [8] Load Data");
            System.out.println("    [9] Roaming Promos");
            System.out.println("    [10] Unli Call & Text");
            System.out.println("    [11] Check Balance");
            System.out.println("    [12] Exit");

            try {
                System.out.print("Enter choice: ");
                int mainMenu = scanner.nextInt();

                switch (mainMenu) {
                    case 1:
                        dataPromo();
                        break;
                    case 2:
                        callPromo();
                        break;
                    case 3:
                        textPromo();
                        break;
                    case 4:
                        call_textPromo();
                        break;
                    case 5:
                        data_call_textCombo();
                        break;
                    case 6:
                        magicData();
                        break;
                    case 7:
                        unliData();
                        break;
                    case 8:
                        loadData();
                        break;
                    case 9:
                        roamingPromo();
                        break;
                    case 10:
                        roamingPromo();
                        break;
                    case 11:
                        checkBalance();
                        break;
                    case 12:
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
