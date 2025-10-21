package com.zoo.species;

import com.zoo.animals.Bird;
import com.zoo.interfaces.IPlayable;

public class Eagle extends Bird implements IPlayable {

    public Eagle(String name, int energyLevel, double wingSpan) {
        super(name, energyLevel, wingSpan);
    }

    @Override
    public void makeSound() {
        setHappinessLevel(getHappinessLevel() + 10);
        System.out.println(name + " screeches: Krii-Krii! (Happiness: " + getHappinessLevel() + ")");
    }

    @Override
    public void eat() {
        setEnergyLevel(getEnergyLevel() + 20);
        setHappinessLevel(getHappinessLevel() + 10);
        System.out.println(name + " eats muwky. Energy: " + getEnergyLevel() + ", Happiness: " + getHappinessLevel());
    }

    @Override
    public void sleep() {
        setEnergyLevel(getEnergyLevel() + 25);
        setHappinessLevel(getHappinessLevel() + 5);
        System.out.println(name + " sleeps on a branch. Energy: " + getEnergyLevel() + ", Happiness: " + getHappinessLevel());
    }

    @Override
    public void uniqueBirdAction() {
        buildNest();
    }

    private void buildNest() {
        setEnergyLevel(getEnergyLevel() - 15);
        setHappinessLevel(getHappinessLevel() + 12);
        System.out.println(name + " builds a strong nest. Energy: " + getEnergyLevel() + ", Happiness: " + getHappinessLevel());
    }

    @Override
    public void play() {
        setEnergyLevel(getEnergyLevel() - 10);
        setHappinessLevel(getHappinessLevel() + 10);
        System.out.println(name + " dives through the air playfully! Energy: " + getEnergyLevel() + ", Happiness: " + getHappinessLevel());
    }
}
