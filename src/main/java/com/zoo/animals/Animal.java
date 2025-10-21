package com.zoo.animals;

import com.zoo.interfaces.IEatable;
import com.zoo.interfaces.ISleepable;


public abstract class Animal implements IEatable, ISleepable {

    protected String name;
    protected int energyLevel;
    protected int happinessLevel;

    public Animal(String name, int energyLevel) {
        this.name = name;
        this.energyLevel = clamp(energyLevel);
        this.happinessLevel = 50; // базовий рівень щастя
    }


    public String getName() { return name; }
    public int getEnergyLevel() { return energyLevel; }
    public int getHappinessLevel() { return happinessLevel; }


    protected void setEnergyLevel(int energyLevel) {
        this.energyLevel = clamp(energyLevel);
    }

    protected void setHappinessLevel(int happinessLevel) {
        this.happinessLevel = clamp(happinessLevel);
    }

    protected int clamp(int value) {
        return Math.max(0, Math.min(value, 100));
    }


    public void displayInfo() {
        System.out.println("Name: " + name +
                ", Energy: " + energyLevel +
                ", Happiness: " + happinessLevel);
    }


    public abstract void makeSound();
    public abstract void eat();
    public abstract void sleep();
}
