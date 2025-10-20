package com.zoo.species;

import com.zoo.animals.Bird;

public class Eagle extends Bird {

    public Eagle (String name, int age, double weight, int energyLevel, double wingSpan) {
        super (name, age, weight, energyLevel, wingSpan);
    }

    @Override
    public void makeSound() {
        setHappinessLevel(getHappinessLevel() + 15);
        System.out.println(name + " screeches: Wiiiiiiiiii! (Happiness: " + getHappinessLevel() + ")");
    }

    @Override
    public void fly() {
        int newEnergy = getEnergyLevel() - 20;
        setEnergyLevel(newEnergy);
        setHappinessLevel(getHappinessLevel() - 10);
        System.out.println(name + " is soaring high! Energy: " + getEnergyLevel() + ", Happiness: " + getHappinessLevel());
    }
}
