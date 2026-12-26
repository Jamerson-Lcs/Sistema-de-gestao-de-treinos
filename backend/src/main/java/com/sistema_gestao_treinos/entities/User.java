package com.sistema_gestao_treinos.entities;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

@MappedSuperclass
public class User implements Serializable {

    /*--------------------Attributes--------------------*/

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private Long userId;

    @Getter
    private String name;

    @Getter
    private String email;

    @Getter
    private String phone;

    @Getter
    private String profilePhotoUrl;

    @Getter
    private LocalDate registrationDate;

    @Getter
    private boolean status;

    /*------------------Constructors-------------------*/
    public User(){

    }

    public User(String name, String email, String phone, String profilePhotoUrl, LocalDate registrationDate) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.profilePhotoUrl = profilePhotoUrl;
        this.registrationDate = registrationDate;
        this.active();
    }

    public User(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    /*--------------------------------------------------------------------*/

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(getUserId(), user.getUserId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getUserId());
    }
    /*---------------------------Methods---------------------------------*/

    public void alterName(String newName){
        this.name = newName;
    }

    public void alterEmail(String newEmail){
        this.email = newEmail;
    }

    public void alterPhone(String newPhone){
        this.phone = newPhone;
    }

    public void alterProfilePhoto(String newLinkPhoto){
        this.profilePhotoUrl = newLinkPhoto;
    }

    public void removeProfilePhoto(){
        this.profilePhotoUrl = null;
    }


    public void active(){
        this.status = true;
    }

    public void disable(){
        this.status = false;
    }

}
