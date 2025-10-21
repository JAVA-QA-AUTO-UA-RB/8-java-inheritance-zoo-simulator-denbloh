package com.zoo.species;

import com.zoo.animals.Bird;
import com.zoo.interfaces.IPlayable;

public class Penguin extends Bird implements IPlayable {

    public Penguin(String name, int energyLevel, double wingSpan) {
        super(name, energyLevel, wingSpan);
    }

    @Override
    public void makeSound() {
        setHappinessLevel(getHappinessLevel() + 10);
        System.out.println(name + " says: Piu-Piu! (Happiness: " + getHappinessLevel() + ")");
    }

    @Override
    public void eat() {
        setEnergyLevel(getEnergyLevel() + 15);
        setHappinessLevel(getHappinessLevel() + 10);
        System.out.println(name + " eats rubky. Energy: " + getEnergyLevel() + ", Happiness: " + getHappinessLevel());
    }

    @Override
    public void sleep() {
        setEnergyLevel(getEnergyLevel() + 25);
        setHappinessLevel(getHappinessLevel() + 5);
        System.out.println(name + " sleeps in an ice cave. Energy: " + getEnergyLevel() + ", Happiness: " + getHappinessLevel());
    }

    @Override
    public void uniqueBirdAction() {
        surfOnIce();
    }

    private void surfOnIce() {
        setEnergyLevel(getEnergyLevel() - 8);
        setHappinessLevel(getHappinessLevel() + 15);
        System.out.println(name + " slides across the ice joyfully! Energy: " + getEnergyLevel() + ", Happiness: " + getHappinessLevel());
    }

    @Override
    public void play() {
        setEnergyLevel(getEnergyLevel() - 5);
        setHappinessLevel(getHappinessLevel() + 15);
        System.out.println(name + " belly-slides on the ice! Energy: " + getEnergyLevel() + ", Happiness: " + getHappinessLevel());
    }
}
