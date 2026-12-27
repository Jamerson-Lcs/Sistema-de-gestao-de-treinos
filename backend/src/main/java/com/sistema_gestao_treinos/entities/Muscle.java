package com.sistema_gestao_treinos.entities;

import jakarta.persistence.*;
import lombok.Getter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Entity
public class Muscle implements Serializable {

    /*---------------Attributes----------------*/
    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long muscleId;

    @Getter
    private String name;

    @Getter
    private String bodyRegion;

    @ManyToMany
    @JoinTable(name = "muscle_muscleGroupTable",
            joinColumns = @JoinColumn(name = "muscle_id"),
            inverseJoinColumns = @JoinColumn(name = "muscleGroup_id") )
    private List<MuscleGroup> muscleGroupList = new ArrayList<>();

    @Getter
    private boolean status; // true mean activated, false mean disabled

    /*---------------Constructors-------------------*/
    public Muscle() {
    }

    public Muscle(String name, String bodyRegion) {
        this.name = name;
        this.bodyRegion = bodyRegion;
        this.active();

    }
    /*----------------------------------------------*/

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Muscle muscle = (Muscle) o;
        return Objects.equals(muscleId, muscle.muscleId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(muscleId);
    }


    /*----------------Methods-----------------*/

    public void alterName(String newName){
        this.name = newName;
    }

    public void alterBodyRegion(String newBodyRegion){
        this.bodyRegion = newBodyRegion;
    }

    public void addMuscleGroup(MuscleGroup muscleGroup){
        muscleGroupList.add(muscleGroup);
    }

    public void rmvMuscleGroup(Long muscleGroupId){
        MuscleGroup muscleGroup = muscleGroupList.stream()
                .filter(c -> c.getMuscleGroupId().equals(muscleGroupId))
                .findFirst().orElse(null);
        muscleGroupList.remove(muscleGroup);
    }

    public List<MuscleGroup> getMuscleGroupList (){
        return Collections.unmodifiableList(muscleGroupList);
    }

    public void active(){
        this.status = true;
    }

    public void disable(){
        this.status = false;
    }
}
