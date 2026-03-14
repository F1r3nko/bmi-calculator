package com.example.bmi_calculator;

import java.io.Serializable;

public class Person implements Serializable {

    private String name;
    private String surname;
    private int age;
    private double weight;
    private int height;
    private double bmi;
    private String gender; // ← NOVÉ

    // Jednoduchý konštruktor – používa sa v UserActivity
    public Person(String name, String surname) {
        this.name = name;
        this.surname = surname;
    }

    // Plný konštruktor – používa sa v MainActivity
    public Person(String name, String surname, int age,
                  double weight, int height, String gender) {
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.weight = weight;
        this.height = height;
        this.gender = gender;
    }

    // Gettery
    public String getName()    { return name; }
    public String getSurname() { return surname; }
    public int getAge()        { return age; }
    public double getWeight()  { return weight; }
    public int getHeight()     { return height; }
    public double getBmi()     { return bmi; }
    public String getGender()  { return gender; }

    // Settery
    public void setName(String name)       { this.name = name; }
    public void setSurname(String surname) { this.surname = surname; }
    public void setAge(int age)            { this.age = age; }
    public void setWeight(double weight)   { this.weight = weight; }
    public void setHeight(int height)      { this.height = height; }
    public void setBmi(double bmi)         { this.bmi = bmi; }
    public void setGender(String gender)   { this.gender = gender; }

    // Pomocná metóda – celé meno naraz
    public String getFullName() {
        return name + " " + surname;
    }
}