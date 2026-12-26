package com.sistema_gestao_treinos.entities;

import jakarta.persistence.*;
import lombok.Getter;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
public class DailyWorkout implements Serializable {

    /*--------------------Attributes--------------------*/

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private Long dailyWorkoutId;

    @Getter
    private WeekDay weekDay;

    @Getter
    private String goal;

    @ManyToMany
    @JoinTable(name="dayWorkout_workoutItemTable",
            joinColumns = @JoinColumn(name="dailyWorkout_id"),
            inverseJoinColumns = @JoinColumn(name = "workoutItem_id"))
    @Getter
    private List<WorkoutItem> workoutItems = new ArrayList<>();

    @Getter
    private Integer estimatedTime;

    @Getter
    private String notes;

    @Getter
    private boolean status;

    @Getter
    private LocalDate creationDate;

    @Getter
    private LocalDate updateDate;

    /*------------------Constructors-------------------*/
    public DailyWorkout(){

    }

    public DailyWorkout(WeekDay weekDay, String goal, Integer estimatedTime, String notes, boolean active, LocalDate creationDate) {
        this.weekDay = weekDay;
        this.goal = goal;
        this.estimatedTime = estimatedTime;
        this.notes = notes;
        this.active();
        this.creationDate = creationDate;
    }

    /*--------------------------------------------------------------------*/

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        DailyWorkout that = (DailyWorkout) o;
        return Objects.equals(getDailyWorkoutId(), that.getDailyWorkoutId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getDailyWorkoutId());
    }
    /*---------------------------Methods---------------------------------*/

    public void alterGoal(String newGoal){
        this.goal = newGoal;
    }

    public void addWorkoutItem(WorkoutItem workoutItem){
        workoutItems.add(workoutItem);
    }

    public void rmvWorkoutItem(Long workoutItemId){
        WorkoutItem workoutItem = workoutItems.stream()
                .filter(c -> c.getWorkoutItemId().equals(workoutItemId))
                .findFirst().orElse(null);
        workoutItems.remove(workoutItem);
    }

    public void alterEstimatedTime(Integer newTime){
        this.estimatedTime = newTime;
    }

    public void alterNotes(String newNotes){
        this.notes = newNotes;
    }

    public void active(){
        this.status = true;
    }

    public void disable(){
        this.status = false;
    }

}
