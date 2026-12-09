package com.sistema_gestao_treinos.entities;

import java.io.Serializable;
import java.time.LocalDate;

public class PhysicalProfile implements Serializable {

    /*--------------------Attributes--------------------*/

    private Long physicalProfileId;

    private Double weight;

    private Double height;

    private Double bmi;

    private BodyType bodyType;

    private LocalDate assessmentDate;

    /*------------------Constructors-------------------*/
    public PhysicalProfile(){

    }

    public PhysicalProfile(Double weight, Double height, BodyType bodyType, LocalDate assessmentDate){

    }

    /*--------------------------------------------------------------------*/

    public boolean equals(Object o){

    }

    public int hashCode(){

    }

    /*---------------------------Methods---------------------------------*/

    public void alterWeight(Double newWeight){

    }

    public void alterHeight(Double newHeight){

    }

    public void alterBodyType(BodyType newBodyType){

    }

    public Double calculateBMI(){

    }

    public void alterAssessmentDate(LocalDate date){

    }

}
