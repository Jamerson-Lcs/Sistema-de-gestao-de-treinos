package com.sistema_gestao_treinos.entities;

import java.io.Serializable;
import java.util.List;

public class PhysicalLimitation implements Serializable {

    /*--------------------Attributes--------------------*/

    private Long limitationId;

    private String name;

    private String description;

    private SeverityLevel severityLevel;

    private String notes;

    private List<Exercise> restrictedExercises;

    private boolean active;

    /*------------------Constructors-------------------*/
    public PhysicalLimitation(){

    }

    public PhysicalLimitation(String name, String description, SeverityLevel severityLevel, String notes, boolean active){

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

    public void alterSeverityLevel(SeverityLevel newLevel){

    }

    public void alterNotes(String newNotes){

    }

    public void addRestrictedExercise(Exercise exercise){

    }

    public void rmvRestrictedExercise(Exercise exercise){

    }

    public void active(){

    }

    public void disable(){

    }

}
