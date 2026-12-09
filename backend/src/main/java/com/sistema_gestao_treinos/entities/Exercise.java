package com.sistema_gestao_treinos.entities;

import java.io.Serializable;
import java.util.List;

public class Exercise implements Serializable {

    /*--------------------Attributes--------------------*/

    private Long exerciseId;

    private String name;

    private String description;

    private List<MuscleGroup> muscleGroups;

    private List<String> equipment;

    private int averageTime;

    private List<PhysicalLimitation> contraindications;

    private boolean active;

    /*------------------Constructors-------------------*/
    public Exercise(){

    }

    public Exercise(String name, String description, int averageTime, boolean active){

    }

    /*--------------------------------------------------------------------*/

    public boolean equals(Object o){

    }

    public int hashCode(){

    }

    /*---------------------------Methods---------------------------------*/

    public void alterName(String newName){

    }

    public void alterDescription(String newDescription){

    }

    public void addEquipment(String equipment){

    }

    public void rmvEquipment(String equipment){

    }

    public void alterAverageTime(Integer newTime){

    }

    public void addMuscleGroup(MuscleGroup muscleGroup){

    }

    public void rmvMuscleGroup(MuscleGroup muscleGroup){

    }

    public void addContraindication(PhysicalLimitation limitation){

    }

    public void rmvContraindication(PhysicalLimitation limitation){

    }

    public void active(){

    }

    public void disable(){

    }

}
