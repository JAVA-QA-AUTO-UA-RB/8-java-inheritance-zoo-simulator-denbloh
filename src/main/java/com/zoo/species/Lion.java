package com.zoo.species;

import com.zoo.animals.Mammal;

public class Lion extends Mammal {

    public Lion (String name, int age, double weight, int energyLevel, String furColor) {
        super (name, age, weight, energyLevel, furColor);
    }

    @Override
    public void makeSound() {
        setHappinessLevel(getHappinessLevel() + 15);
        System.out.println(name + " roars: Grrrr! (Happiness: " + getHappinessLevel() + ")");
    }

    public void hunt() {
        int newEnergy = getEnergyLevel() - 25;
        setEnergyLevel(newEnergy);
        setHappinessLevel(getHappinessLevel() - 15);
        System.out.println(name + " is hunting! Energy: " + getEnergyLevel() + ", Happiness: " + getHappinessLevel());
    }
}
