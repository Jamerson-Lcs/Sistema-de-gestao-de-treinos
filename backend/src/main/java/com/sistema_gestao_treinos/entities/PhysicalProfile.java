package com.sistema_gestao_treinos.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

@Entity
public class PhysicalProfile implements Serializable {

    /*--------------------Attributes--------------------*/

    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long physicalProfileId;

    @Getter
    private Double weight;

    @Getter
    private Double height;

    @Getter
    private Double bmi;

    @Getter
    private BodyType bodyType;

    @Getter
    private LocalDate assessmentDate;

    /*------------------Constructors-------------------*/
    public PhysicalProfile(){

    }

    public PhysicalProfile(Double weight, Double height, Double bmi, BodyType bodyType, LocalDate assessmentDate) {
        this.weight = weight;
        this.height = height;
        this.calculateBMI();
        this.bodyType = bodyType;
        this.assessmentDate = assessmentDate;
    }

    /*--------------------------------------------------------------------*/

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PhysicalProfile that = (PhysicalProfile) o;
        return Objects.equals(getPhysicalProfileId(), that.getPhysicalProfileId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getPhysicalProfileId());
    }

    /*---------------------------Methods---------------------------------*/

    public void alterWeight(Double newWeight){
        this.weight = newWeight;
    }

    public void alterHeight(Double newHeight){
        this.height = newHeight;
    }

    public void alterBodyType(BodyType newBodyType){
        this.bodyType = newBodyType;
    }

    public Double calculateBMI(){
        this.bmi = getWeight()/(getHeight() * getHeight());
        return this.bmi;
    }

    public void alterAssessmentDate(LocalDate date){
        this.assessmentDate = date;
    }

}
