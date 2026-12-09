package com.sistema_gestao_treinos.entities;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

public class DailyWorkout implements Serializable {

    /*--------------------Attributes--------------------*/

    private Long dailyWorkoutId;

    private WeekDay weekDay;

    private String goal;

    private List<WorkoutItem> workoutItems;

    private Integer estimatedTime;

    private String notes;

    private boolean active;

    private LocalDate creationDate;

    private LocalDate updateDate;

    /*------------------Constructors-------------------*/
    public DailyWorkout(){

    }

    public DailyWorkout(WeekDay weekDay, String goal, Integer estimatedTime, String notes, boolean active){

    }

    /*--------------------------------------------------------------------*/

    public boolean equals(Object o){

    }

    public int hashCode(){

    }

    /*---------------------------Methods---------------------------------*/

    public void alterName(String newName){

    }

    public void alterGoal(String newGoal){

    }

    public void addWorkoutItem(WorkoutItem workoutItem){

    }

    public void rmvWorkoutItem(WorkoutItem workoutItem){

    }

    public void alterEstimatedTime(Integer newTime){

    }

    public void alterNotes(String newNotes){

    }

    public void active(){

    }

    public void disable(){

    }

}
