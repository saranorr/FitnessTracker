/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fitnesstracker;

/**
 *
 * @author saran
 */
public class Workout {
    String activityName;
    int durationInMinutes;
    double intensityLevel;

    public Workout(String activityName, int durationInMinutes, double intensityLevel) {
        this.activityName = activityName;
        this.durationInMinutes = durationInMinutes;
        this.intensityLevel = intensityLevel;
    }

    public double getCaloriesBurned() {
        return durationInMinutes * intensityLevel * 5;
    }
}
