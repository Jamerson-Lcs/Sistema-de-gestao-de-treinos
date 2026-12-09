package com.sistema_gestao_treinos.entities;

import java.io.Serializable;

public class WorkoutItem implements Serializable {

    /*--------------------Attributes--------------------*/

    private Long workoutItemId;

    private Exercise exercise;

    private Integer sets;

    private Integer reps;

    private Integer restTime;

    private Integer totalItemTime;

    private String notes;

    /*------------------Constructors-------------------*/
    public WorkoutItem(){

    }

    public WorkoutItem(Exercise exercise, Integer sets, Integer reps, Integer restTime, Integer totalItemTime, String notes){

    }

    /*--------------------------------------------------------------------*/

    public boolean equals(Object o){

    }

    public int hashCode(){

    }

    /*---------------------------Methods---------------------------------*/

    public void alterExercise(Exercise newExercise){

    }

    public void alterSets(Integer newSets){

    }

    public void alterReps(Integer newReps){

    }

    public void alterLoad(Double newLoad){

    }

    public void alterRestTime(Integer newTime){

    }

    public void alterTotalItemTime(Integer newTime){

    }

    public void alterOrder(Integer newOrder){

    }

    public void alterNotes(String newNotes){

    }

}
