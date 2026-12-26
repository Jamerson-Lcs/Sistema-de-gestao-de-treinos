package com.sistema_gestao_treinos.entities;

import jakarta.persistence.*;
import lombok.Getter;

import java.io.Serializable;
import java.util.Objects;

@Entity
public class WorkoutItem implements Serializable {

    /*--------------------Attributes--------------------*/

    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long workoutItemId;

    @ManyToOne(cascade = CascadeType.ALL)
    private Exercise exercise;

    @Getter
    private Integer sets;

    @Getter
    private Integer reps;

    @Getter
    private Integer restTime;

    @Getter
    private Integer totalItemTime;

    @Getter
    private String notes;

    /*------------------Constructors-------------------*/
    public WorkoutItem(){

    }

    public WorkoutItem(Exercise exercise, Integer sets, Integer reps, Integer restTime, Integer totalItemTime) {
        this.exercise = exercise;
        this.sets = sets;
        this.reps = reps;
        this.restTime = restTime;
        this.totalItemTime = totalItemTime;
    }

    /*--------------------------------------------------------------------*/

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        WorkoutItem that = (WorkoutItem) o;
        return Objects.equals(workoutItemId, that.workoutItemId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(workoutItemId);
    }

    /*---------------------------Methods---------------------------------*/

    public void alterExercise(Exercise newExercise){
        this.exercise = newExercise;
    }

    public void alterSets(Integer newSets){
        this.sets = newSets;
    }

    public void alterReps(Integer newReps){
        this.reps = newReps;
    }

    public void alterRestTime(Integer newTime){
        this.restTime = newTime;
    }

    public void alterTotalItemTime(Integer newTime){
        this.totalItemTime = newTime;
    }

    public void alterNotes(String newNotes){
        this.notes = newNotes;
    }

}
