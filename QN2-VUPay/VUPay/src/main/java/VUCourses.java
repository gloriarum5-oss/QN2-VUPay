/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author GPP
 */
public class VUCourses {
   
    public static void main(String[] args) {

        // Declare variables
        String moduleCode;
        String moduleName;
        int tuition;

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Prompt user to enter module code
        System.out.println("Enter Module Code (BSF, BIT, BCS, BCE): ");
        moduleCode = input.nextLine().toUpperCase();

        // Determine course details
        switch (moduleCode) {

            case "BSF":
                moduleName = "BSc. Software Engineering";
                tuition = 900000;
                System.out.println("Module Name: " + moduleName);
                System.out.println("Tuition: UGX " + tuition);
                break;

            case "BIT":
                moduleName = "BSc. Information Technology";
                tuition = 750000;
                System.out.println("Module Name: " + moduleName);
                System.out.println("Tuition: UGX " + tuition);
                break;

            case "BCS":
                moduleName = "BSc. Computer Science";
                tuition = 800000;
                System.out.println("Module Name: " + moduleName);
                System.out.println("Tuition: UGX " + tuition);
                break;

            case "BCE":
                moduleName = "BSc. Computer Engineering";
                tuition = 950000;
                System.out.println("Module Name: " + moduleName);
                System.out.println("Tuition: UGX " + tuition);
                break;

            default:
                System.out.println("Wrong Module Code details");
        }

        input.close();
    }
}
 
    
    
    

