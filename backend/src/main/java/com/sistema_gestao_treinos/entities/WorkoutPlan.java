package com.sistema_gestao_treinos.entities;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

public class WorkoutPlan implements Serializable {

    /*--------------------Attributes--------------------*/

    private Long workoutPlanId;

    private int daysPerWeek;

    private Student student;

    private Instructor instructor;

    private LocalDate documentDate;

    private LocalDate startDate;

    private LocalDate endDate;

    private String description;

    private boolean active;

    private List<DailyWorkout> dailyWorkouts;

    /*------------------Constructors-------------------*/
    public WorkoutPlan(){

    }

    public WorkoutPlan(int daysPerWeek, Student student, Instructor instructor, LocalDate documentDate, LocalDate startDate, LocalDate endDate, String description, boolean active){

    }

    /*--------------------------------------------------------------------*/

    public boolean equals(Object o){

    }

    public int hashCode(){

    }

    /*---------------------------Methods---------------------------------*/

    public void alterDaysPerWeek(int newDays){

    }

    public void alterStudent(Student newStudent){

    }

    public void alterInstructor(Instructor newInstructor){

    }

    public void alterDocumentDate(LocalDate newDate){

    }

    public void alterStartDate(LocalDate newStartDate){

    }

    public void alterEndDate(LocalDate newEndDate){

    }

    public void alterDescription(String newDescription){

    }

    public void addDailyWorkout(DailyWorkout newDailyWorkout){

    }

    public void rmvDailyWorkout(DailyWorkout dailyWorkout){

    }

    public void active(){

    }

    public void disable(){

    }

}
