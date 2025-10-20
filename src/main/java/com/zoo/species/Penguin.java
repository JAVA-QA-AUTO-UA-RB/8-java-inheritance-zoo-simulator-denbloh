package com.zoo.species;

import com.zoo.animals.Bird;

public class Penguin extends Bird {
    public Penguin (String name, int age, double weight, int energyLevel, double wingSpan) {
        super (name, age, weight, energyLevel, wingSpan);
    }

    @Override
    public void makeSound() {
        setHappinessLevel(getHappinessLevel() + 15);
        System.out.println(name + " says: Piu Piu! (Happiness: " + getHappinessLevel() + ")");
    }

    public void swim() {
        int newEnergy = getEnergyLevel() - 10;
        setEnergyLevel(newEnergy);
        setHappinessLevel(getHappinessLevel() - 10);
        System.out.println(name + " is swimming happily! Energy: " + getEnergyLevel() + ", Happiness: " + getHappinessLevel());
    }

    @Override
    public void fly() {
        System.out.println(name + " cannot fly, but swims instead!");
        swim();
    }
}
