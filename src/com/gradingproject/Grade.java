package com.gradingproject;

//Inheritance: the `extends` keyword declares Pet as the superclass of Cat. 
//With `extends `, the Cat class now `inherits` attributes and behaviros from Pet.  
public class Grade extends Student {

    //attributes
    private int grade;

    //constructor method
    public void Student(int grade, String name){
        //the super() method accesses the public variable in the superclass, Pet.java
        super(name);
        this.grade = grade;
    }

    //behaviors
    public void doxStudent() {
        System.out.println(name + "has a" + grade + "%");

    }
}