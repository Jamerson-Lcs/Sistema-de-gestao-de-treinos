package com.sistema_gestao_treinos.entities;

import jakarta.persistence.Entity;
import lombok.Getter;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Instructor extends User implements Serializable {

    /*--------------------Attributes--------------------*/

    @Getter
    private String cref;

    @Getter
    private String password;

    private List<Student> students = new ArrayList<>();

    @Getter
    private LocalDateTime lastLogin;

    private List<WorkoutPlan> workoutPlans = new ArrayList<>();

    /*------------------Constructors-------------------*/
    public Instructor() {
        super();
    }

    public Instructor(String name, String email, String phone, String cref, String password) {
        super(name, email, phone);
        this.cref = cref;
        this.password = password;
    }

    /*---------------------------Methods---------------------------------*/

    public void alterCref(String newCref) {
        this.cref = newCref;

    }

    public void alterPassword(String newPassword) {
        this.password = newPassword;

    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void rmvStudent(Long studentId) {
        Student student = students.stream()
                .filter(c -> c.equals(studentId))
                .findFirst().orElse(null);
        students.remove(student);
    }


    public void addWorkoutPlan(WorkoutPlan plan) {
        workoutPlans.add(plan);
    }

    public void rmvWorkoutPlan(Long planId) {
        WorkoutPlan workoutPlan = workoutPlans.stream()
                .filter(c -> c.equals(planId))
                .findFirst().orElse(null);
    }
}
