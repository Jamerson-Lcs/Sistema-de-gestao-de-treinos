package com.sistema_gestao_treinos.entities;

import jakarta.persistence.*;
import lombok.Getter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
public class PhysicalLimitation implements Serializable {

    /*--------------------Attributes--------------------*/

    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long limitationId;

    @Getter
    private String name;

    @Getter
    private String description;

    @Getter
    private SeverityLevel severityLevel;

    @Getter
    private String notes;

    @ManyToMany
    @JoinTable(name = "limitation_exerciseTable",
            joinColumns = @JoinColumn(name = "limitation_id"),
            inverseJoinColumns = @JoinColumn(name = "exercise_id") )
    private List<Exercise> restrictedExercises = new ArrayList<>();

    @Getter
    private boolean status;

    /*------------------Constructors-------------------*/
    public PhysicalLimitation(){

    }

    public PhysicalLimitation( String name, String description, SeverityLevel severityLevel, String notes) {
        this.name = name;
        this.description = description;
        this.severityLevel = severityLevel;
        this.notes = notes;
        this.active();
    }

    public PhysicalLimitation(String name, String description, SeverityLevel severityLevel) {
        this.name = name;
        this.description = description;
        this.severityLevel = severityLevel;
        this.active();
    }

    /*--------------------------------------------------------------------*/

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PhysicalLimitation that = (PhysicalLimitation) o;
        return Objects.equals(limitationId, that.limitationId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(limitationId);
    }

    /*---------------------------Methods---------------------------------*/

    public void alterName(String newName){
        this.name = newName;
    }

    public void alterDescription(String newDescription){
        this.description = newDescription;
    }

    public void alterSeverityLevel(SeverityLevel newLevel){
        this.severityLevel = newLevel;
    }

    public void alterNotes(String newNotes){
        this.notes = newNotes;
    }

    public void addRestrictedExercise(Exercise exercise){
        restrictedExercises.add(exercise);
    }

    public void rmvRestrictedExercise(Long exerciseId){
        Exercise exercise = restrictedExercises.stream()
                .filter(c -> c.getExerciseId().equals(exerciseId))
                .findFirst().orElse(null);
        restrictedExercises.remove(exercise);
    }

    public void active(){
        this.status= true;
    }

    public void disable(){
        this.status= false;

    }

}
