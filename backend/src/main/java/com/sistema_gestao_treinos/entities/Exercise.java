package com.sistema_gestao_treinos.entities;

import jakarta.persistence.*;
import lombok.Getter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
public class Exercise implements Serializable {

    /*--------------------Attributes--------------------*/

    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long exerciseId;

    @Getter
    private String name;

    @Getter
    private String description;

    @ManyToMany(mappedBy = "exercises")
    private List<MuscleGroup> muscleGroupsList = new ArrayList<>();

    private List<String> equipamentList = new ArrayList<>();

    @Getter
    private int averageTime;

    @ManyToMany(mappedBy = "restrictedExercises")
    private List<PhysicalLimitation> contraindicationsList = new ArrayList<>();

    @Getter
    private boolean status; // true mean activated, false mean disabled

    /*------------------Constructors-------------------*/
    public Exercise(){

    }

    public Exercise(String name, String description, int averageTime) {
        this.name = name;
        this.description = description;
        this.averageTime = averageTime;
        this.active();
    }


    /*--------------------------------------------------------------------*/

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Exercise exercise = (Exercise) o;
        return Objects.equals(exerciseId, exercise.exerciseId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(exerciseId);
    }

    /*---------------------------Methods---------------------------------*/

    public void alterName(String newName){
        this.name =  newName;
    }

    public void alterDescription(String newDescription){
        this.description = newDescription;
    }

    public void addEquipment(String newEquipment){
        equipamentList.add(newEquipment);
    }

    public void rmvEquipment(String equipment){
        String equipament = equipamentList.stream()
                .filter(c ->c.equals(equipment))
                .findFirst().orElse(null);
            equipamentList.remove(equipament);
    }

    public void alterAverageTime(Integer newTime){
        this.averageTime = newTime;
    }

    public void addMuscleGroup(MuscleGroup newMuscleGroup){
        muscleGroupsList.add(newMuscleGroup);
    }

    public void rmvMuscleGroup(long muscleGroupId){
        MuscleGroup muscleGroup = muscleGroupsList.stream()
                .filter(c -> c.getMuscleGroupId().equals(muscleGroupId))
                .findFirst().orElse(null);
        muscleGroupsList.remove(muscleGroup);
    }

    public void addContraindication(PhysicalLimitation limitation){
        contraindicationsList.add(limitation);
    }

    public void rmvContraindication(Long limitationId){
        PhysicalLimitation limitation = contraindicationsList.stream()
                .filter(c -> c.getLimitationId().equals(limitationId))
                .findFirst().orElse(null);
        contraindicationsList.remove(limitation);
    }

    public void active(){
        this.status = true;
    }

    public void disable(){
        this.status = false;
    }

}
