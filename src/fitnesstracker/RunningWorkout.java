/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fitnesstracker;

public class RunningWorkout extends Workout {
    boolean isTreadmill;

    public RunningWorkout(String activityName, int durationInMinutes, double intensityLevel, boolean isTreadmill) {
        super(activityName, durationInMinutes, intensityLevel);
        this.isTreadmill = isTreadmill;
    }

    @Override
    public double getCaloriesBurned() {
        double score = super.getCaloriesBurned();
        if (isTreadmill) {
            score *= 0.9;
        }
        return score;
    }
}

