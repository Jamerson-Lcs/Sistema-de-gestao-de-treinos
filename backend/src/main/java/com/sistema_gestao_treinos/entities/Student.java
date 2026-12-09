package com.sistema_gestao_treinos.entities;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public class Student extends User implements Serializable {

    /*--------------------Attributes--------------------*/

    private Sex sex;

    private LocalDate birthDate;

    private List<String> progressPhotos;

    private String notes;

    private List<String> availableDays;

    private Integer availableHoursPerDay;

    private Set<PhysicalLimitation> physicalLimitations;

    private List<WorkoutPlan> workoutPlans;

    private List<PhysicalProfile> evolutions;

    private List<String> goals;

    /*------------------Constructors-------------------*/
    public Student(){

    }

    public Student(Sex sex, LocalDate birthDate, String notes, Integer availableHoursPerDay){

    }

    /*---------------------------Methods---------------------------------*/

    public void alterBirthDate(LocalDate newDate){

    }

    public void addAvailableDay(String day){

    }

    public void rmvAvailableDay(String day){

    }

    public void alterAvailableTimePerDay(Integer newTime){

    }

    public void addProgressPhoto(String photo){

    }

    public void rmvProgressPhoto(String photo){

    }

    public void alterNotes(String notes){

    }

    public void addPhysicalLimitation(PhysicalLimitation limitation){

    }

    public void rmvPhysicalLimitation(PhysicalLimitation limitation){

    }

    public void addWorkoutPlan(WorkoutPlan plan){

    }

    public void rmvWorkoutPlan(WorkoutPlan plan){

    }

    public void addEvolution(PhysicalProfile evolution){

    }

    public void rmvEvolution(PhysicalProfile evolution){

    }

    public void addGoal(String newGoal){

    }

    public void rmvGoal(String goal){

    }

}
