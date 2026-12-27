package com.sistema_gestao_treinos.entities;

import jakarta.persistence.Entity;
import lombok.Getter;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Student extends User implements Serializable {

    /*--------------------Attributes--------------------*/

    @Getter
    private Sex sex;

    @Getter
    private LocalDate birthDate;

    private List<String> progressPhotos = new ArrayList<>();

    @Getter
    private String notes;

    private List<String> availableDays= new ArrayList<>();

    @Getter
    private Integer availableHoursPerDay;

    private List<PhysicalLimitation> physicalLimitations= new ArrayList<>();

    private List<WorkoutPlan> workoutPlans= new ArrayList<>();

    private List<PhysicalProfile> evolutions= new ArrayList<>();

    private List<String> goals= new ArrayList<>();

    /*------------------Constructors-------------------*/
    public Student(){

    }

    public Student(String name, String email, String phone, Sex sex, LocalDate birthDate, String notes, Integer availableHoursPerDay){
        super(name, email, phone);
    }

    /*---------------------------Methods---------------------------------*/

    public void alterBirthDate(LocalDate newDate){
        this.birthDate= newDate;
    }

    public void addAvailableDay(String day){
        availableDays.add(day);
    }

    public void rmvAvailableDay(String day){
        String availableDay = availableDays.stream()
                .filter(c ->c.equals(day))
                .findFirst().orElse(null);
            availableDays.remove(availableDay);
    }

    public void alterAvailableTimePerDay(Integer newTime){
        this.availableHoursPerDay= newTime;
    }

    public void addProgressPhoto(String newPhotoLink){
        progressPhotos.add(newPhotoLink);
    }

    public void rmvProgressPhoto(String photoLink){
        progressPhotos.remove(photoLink);
    }

    public void alterNotes(String newNotes){
        this.notes = newNotes;
    }

    public void addPhysicalLimitation(PhysicalLimitation limitation){
        physicalLimitations.add(limitation);
    }

    public void rmvPhysicalLimitation(Long limitationId){
        PhysicalLimitation limitation = physicalLimitations.stream()
                .filter(c -> c.getLimitationId().equals(limitationId))
                .findFirst().orElse(null);
        physicalLimitations.remove(limitation);
    }

    public void addWorkoutPlan(WorkoutPlan plan){
        workoutPlans.add(plan);
    }

    public void rmvWorkoutPlan(Long planId){
        WorkoutPlan workoutPlan = workoutPlans.stream()
                .filter(c -> c.getWorkoutPlanId().equals(planId))
                .findFirst().orElse(null);
        workoutPlans.remove(workoutPlan);
    }

    public void addEvolution(PhysicalProfile evolution){
        evolutions.add(evolution);
    }

    public void rmvEvolution(Long evolutionId){
        PhysicalProfile physicalProfile = evolutions.stream()
                .filter(c -> c.getPhysicalProfileId().equals(evolutionId))
                .findFirst().orElse(null);
        evolutions.remove(physicalProfile);
    }

    public void addGoal(String newGoal){
        goals.add(newGoal);
    }

    public void rmvGoal(String goalToBeRemoved){
        String goal = goals.stream()
                .filter(c -> c.equals(goalToBeRemoved))
                .findFirst().orElse(null);
        goals.remove(goal);
    }

}
