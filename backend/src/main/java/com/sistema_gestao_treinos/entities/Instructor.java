package com.sistema_gestao_treinos.entities;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

public class Instructor extends User implements Serializable {

    /*--------------------Attributes--------------------*/

    private String cref;

    private String password;

    private List<Student> students;

    private LocalDateTime lastLogin;

    private List<WorkoutPlan> workoutPlans;

    private List<String> permissions;

    /*------------------Constructors-------------------*/
    public Instructor(){

    }

    public Instructor(String cref, String password){

    }

    /*---------------------------Methods---------------------------------*/

    public void alterCref(String newCref){

    }

    public void alterPassword(String newPassword){

    }

    public void addStudent(Student student){

    }

    public void rmvStudent(Student student){

    }

    public void alterPermission(String permission){

    }

    public void addWorkoutPlan(WorkoutPlan plan){

    }

    public void rmvWorkoutPlan(WorkoutPlan plan){

    }

}
