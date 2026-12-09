package com.sistema_gestao_treinos.entities;

import java.io.Serializable;
import java.time.LocalDate;

public class User implements Serializable {

    /*--------------------Attributes--------------------*/

    private Long userId;

    private String name;

    private String email;

    private String phone;

    private String profilePhotoUrl;

    private LocalDate registrationDate;

    private boolean active;

    /*------------------Constructors-------------------*/
    public User(){

    }

    public User(String name, String email, String phone, String profilePhotoUrl){

    }

    /*--------------------------------------------------------------------*/

    public boolean equals(Object o){

    }

    public int hashCode(){

    }

    /*---------------------------Methods---------------------------------*/

    public void alterName(String newName){

    }

    public void alterEmail(String newEmail){

    }

    public void alterPhone(String newPhone){

    }

    public void alterProfilePhoto(String newPhoto){

    }

    public void removeProfilePhoto(){

    }

    public void registerLogin(){

    }

    public void active(){

    }

    public void disable(){

    }

}
