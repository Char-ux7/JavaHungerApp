/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hungerstatus;
import java.util.Scanner;
/**
 *
 * @author RC_Student_lab
 */
public class Hungerstatus {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner hunger = new Scanner(System.in);
        
        System.out.println("wassup what is your name?");
        String name = hunger.nextLine();
        
        System.out.println("wassup " + name + " what is your favourite meal?");
        String favMeal = hunger.nextLine();
        
        System.out.println("ayo " + name + " are you still hugry? (yes/no)");
        String hungry = hunger.nextLine().toLowerCase();
        
        while (hungry.equals("yes")){
            System.out.println("o ka loma " + favMeal + " gape");
            
            System.out.println(name + " you still hungry bruv?");
            
            hungry = hunger.nextLine().toLowerCase();//update primiing input
        
        }
            while(!hungry.equals("yes") && !hungry.equals("no")){
                System.out.println("dude, select either yes or no");
                System.out.println("ayo " + name + " you hungry? (yes/no)");
                hungry = hunger.nextLine().toLowerCase();
            }
            
            System.out.println("danko, now you're full");
            hunger.close();
           
        }
        
        
}
   
