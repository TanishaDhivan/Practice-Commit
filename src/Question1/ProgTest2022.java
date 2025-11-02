/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Question1;

/**
 *
 * @author dhiva
 */
public class ProgTest2022 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         // Months
        String[] months = {"JAN", "FEB", "MAR", "APR", "MAY", "JUN"};
        
        // 2D array: rows = months, cols = categories (Bathrooms, Kitchens, Garden)
        int[][] makeovers = {
            {8, 2, 5},   // JAN
            {7, 4, 5},   // FEB
            {5, 5, 2},   // MAR
            {2, 2, 3},   // APR
            {7, 7, 9},   // MAY
            {7, 8, 5}    // JUN
        };
        
        // Print header
        System.out.println("HOME MAKEOVER REPORT");
        System.out.println("------------------------------------------------");
        System.out.println("Month   Bathrooms   Kitchens   Garden");
        
        // Print data (just using spaces between values)
        for (int i = 0; i < months.length; i++) {
            System.out.println(months[i] + "      " + makeovers[i][0] + "          " 
                               + makeovers[i][1] + "          " + makeovers[i][2]);
        }
        
        System.out.println("------------------------------------------------");
        System.out.println("MONTHLY TOTALS");
        System.out.println("------------------------------------------------");
        
        // Calculate totals and check if >= 15
        for (int i = 0; i < months.length; i++) {
            int total = makeovers[i][0] + makeovers[i][1] + makeovers[i][2];
            
            if (total >= 15) {
                System.out.println(months[i] + "  " + total + "  ***");
            } else {
                System.out.println(months[i] + "  " + total);
            }
        }
    }
    
}
