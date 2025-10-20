package com.zoo.animals;

public class Animal {

    protected String name;
    protected int age;
    protected double weight;
    private int energyLevel;
    private int happinessLevel;

    public Animal(String name, int age, double weight, int energyLevel) {
        this.name = name;
        this.age = age;
        this.weight = weight;
        this.energyLevel = Math.max(0, Math.min(energyLevel, 100));
        this.happinessLevel = 40;
    }

    public void eat() {
        energyLevel = Math.min(energyLevel + 20, 100);
        happinessLevel = Math.min(happinessLevel + 10, 100);
        System.out.println(name + " is eating. Energy: " + energyLevel + ", Happiness: " + happinessLevel);
    }

    public void sleep() {
        energyLevel = Math.min(energyLevel + 30, 100);
        happinessLevel = Math.min(happinessLevel + 5, 100);
        System.out.println(name + " is sleeping. Energy: " + energyLevel + ", Happiness: " + happinessLevel);
    }

    public void makeSound() {
        happinessLevel = Math.min(happinessLevel + 5, 100);
        System.out.println(name + " makes an animal sound! (Happiness: " + happinessLevel + ")");
        decreaseEnergy(5);
    }

    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age + ", Weight: " + weight + "kg" + ", Energy: " + energyLevel + ", Happiness: " + happinessLevel );
    }


    public String getName() { return name; }
    public int getAge() { return age; }
    public double getWeight() { return weight; }
    public int getEnergyLevel() { return energyLevel; }
    public int getHappinessLevel() { return happinessLevel; }


    protected void decreaseEnergy(int amount) {
        setEnergyLevel(energyLevel - amount);
    }

    protected void setEnergyLevel(int energyLevel) {
        this.energyLevel = Math.max(0, Math.min(energyLevel, 100));
    }

    protected void setHappinessLevel(int happinessLevel) {
        this.happinessLevel = Math.max(0, Math.min(happinessLevel, 100));
    }

}
