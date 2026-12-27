package com.sistema_gestao_treinos.entities;

import jakarta.persistence.*;
import lombok.Getter;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
public class WorkoutPlan implements Serializable {

    /*--------------------Attributes--------------------*/
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private Long workoutPlanId;

    @Getter
    private int daysPerWeek;

    @ManyToOne
    @Getter
    private Student student;

    @ManyToOne
    @Getter
    private Instructor instructor;

    @Getter
    private LocalDate documentDate;

    @Getter
    private LocalDate startDate;

    @Getter
    private LocalDate endDate;

    @Getter
    private String description;

    @Getter
    private boolean status;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true,mappedBy = "planWorkout_id")
    @Getter
    private List<DailyWorkout> dailyWorkouts = new ArrayList<>();

    /*------------------Constructors-------------------*/
    public WorkoutPlan() {
    }

    public WorkoutPlan(int daysPerWeek, Student student, Instructor instructor,
                       LocalDate documentDate, LocalDate startDate,
                       LocalDate endDate, String description) {

        this.daysPerWeek = daysPerWeek;
        this.student = student;
        this.instructor = instructor;
        this.documentDate = documentDate;
        this.startDate = startDate;
        this.endDate = endDate;
        this.description = description;
        this.active();
    }

    /*--------------------------------------------------------------------*/
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        WorkoutPlan that = (WorkoutPlan) o;
        return Objects.equals(getWorkoutPlanId(), that.getWorkoutPlanId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getWorkoutPlanId());
    }

    /*---------------------------Methods---------------------------------*/
    public void alterDaysPerWeek(int newDays) {
        this.daysPerWeek = newDays;
    }

    public void alterStudent(Student newStudent) {
        this.student = newStudent;
    }

    public void alterInstructor(Instructor newInstructor) {
        this.instructor = newInstructor;
    }

    public void alterDocumentDate(LocalDate newDate) {
        this.documentDate = newDate;
    }

    public void alterStartDate(LocalDate newStartDate) {
        this.startDate = newStartDate;
    }

    public void alterEndDate(LocalDate newEndDate) {
        this.endDate = newEndDate;
    }

    public void alterDescription(String newDescription) {
        this.description = newDescription;
    }

    public void addDailyWorkout(DailyWorkout newDailyWorkout) {
        dailyWorkouts.add(newDailyWorkout);
    }

    public void rmvDailyWorkout(Long dailyWorkoutId) {
        DailyWorkout dailyWorkout = dailyWorkouts.stream()
                .filter(c -> c.getDailyWorkoutId().equals(dailyWorkoutId))
                .findFirst().orElse(null);

        dailyWorkouts.remove(dailyWorkout);
    }

    public void active() {
        this.status = true;
    }

    public void disable() {
        this.status = false;
    }
}