/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Question2;
import java.util.*;
/**
 *
 * @author dhiva
 */
public class UseStaff {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter the current staff number: ");
        int staffNumber = scanner.nextInt();
        scanner.nextLine();
        
        System.out.println("Enter the staff hiring location: ");
        String staffLocation = scanner.nextLine();
        
        // class that has constructor and then class with variable = class with constructor(variables)
        StaffHiring staff = new StaffHiring(staffNumber, staffLocation);
        
        //class with variable.the method 
        staff.printStaffHiring();
    }
    
}
