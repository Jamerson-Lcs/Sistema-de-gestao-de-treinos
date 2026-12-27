package com.sistema_gestao_treinos.entities;

import jakarta.persistence.*;
import lombok.Getter;

import java.io.Serializable;
import java.util.*;

@Entity
public class MuscleGroup implements Serializable {

    /*--------------------Attributes--------------------*/

    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long muscleGroupId;

    @Getter
    private String name;

    @Getter
    private String description;

    @Getter
    private String bodyRegion;

    @ManyToMany(mappedBy = "muscleGroupList")
    private List<Muscle> muscles = new ArrayList<>() ;

    @ManyToMany
    @JoinTable(name = "muscleGroup_exerciseTable",
            joinColumns = @JoinColumn(name = "muscleGroup_id"),
            inverseJoinColumns = @JoinColumn(name = "exercise_id") )
    private List<Exercise> exercises = new ArrayList<>();

    @Getter
    private boolean status;// true mean activated, false mean disabled


    /*------------------Constructors-------------------*/
    public MuscleGroup() {}

    public MuscleGroup(String name, String description, String bodyRegion) {
        this.name = name;
        this.description = description;
        this.bodyRegion = bodyRegion;
        this.active();
    }

    /*--------------------------------------------------------------------*/

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        MuscleGroup that = (MuscleGroup) o;
        return Objects.equals(getMuscleGroupId(), that.getMuscleGroupId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getMuscleGroupId());
    }
    /*---------------------------Methods---------------------------------*/

    public void alterName(String name){
        this.name = name;
    }

    public void alterDescription(String newDescription){
        this.description = newDescription;
    }

    public void alterbodyRegion(String newBodyRegion){
        this.bodyRegion = newBodyRegion;
    }

    public void addMuscle(Muscle newMuscle){
        muscles.add(newMuscle);
    }

    public void rmvMuscle(Long muscleId){
          try {
              Muscle muscle = muscles.stream()
                      .filter(c -> c.getMuscleId().equals(muscleId))
                      .findFirst().orElseThrow();
              muscles.remove(muscle);
          }catch (NoSuchElementException e){
              System.out.println("Músculo não encontrado!");
          }
    }

    public void addExercise(Exercise newExercise){
        exercises.add(newExercise);
    }

    public void rmvExercise(Long exerciseId){
        Exercise exercise = exercises.stream()
                .filter(c -> c.getExerciseId().equals(exerciseId))
                .findFirst().orElse(null);
        exercises.remove(exercise);
    }

    public void active(){
        this.status = true;
    }

    public void disable(){
        this.status = false;
    }



}
