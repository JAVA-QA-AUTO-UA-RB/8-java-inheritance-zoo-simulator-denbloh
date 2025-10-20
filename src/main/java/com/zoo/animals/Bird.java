package com.zoo.animals;

public class Bird extends Animal {
    protected double wingSpan;

    public Bird (String name, int age, double weight, int energyLevel, double wingSpan) {
        super (name, age, weight, energyLevel);
        this.wingSpan = wingSpan;
    }

    @Override
    public void makeSound() {
        setHappinessLevel(getHappinessLevel() + 15);
        System.out.println(name + " chirps melodiously! (Happiness: " + getHappinessLevel() + ")");
    }

    public void fly() {
        int newEnergy = getEnergyLevel() - 15;
        setEnergyLevel(newEnergy);
        setHappinessLevel(getHappinessLevel() + 8);
        System.out.println(name + " is flying! Energy: " + getEnergyLevel() + ", Happiness: " + getHappinessLevel());
    }
}
