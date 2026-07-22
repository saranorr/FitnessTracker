/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fitnesstracker;

/**
 *
 * @author saran
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Workout w1 = new RunningWorkout("Morning Run", 30, 1.5, true);
        System.out.println("Calories burned: " + w1.getCaloriesBurned());
   
    }
    
}
