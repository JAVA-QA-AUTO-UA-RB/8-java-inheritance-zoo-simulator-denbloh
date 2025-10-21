package com.zoo.species;

import com.zoo.animals.Mammal;
import com.zoo.interfaces.IPlayable;

public class Elephant extends Mammal implements IPlayable {

    public Elephant(String name, int energyLevel, String furColor) {
        super(name, energyLevel, furColor);
    }

    @Override
    public void makeSound() {
        setHappinessLevel(getHappinessLevel() + 5);
        System.out.println(name + " trumpets loudly! (Happiness: " + getHappinessLevel() + ")");
    }

    @Override
    public void eat() {
        setEnergyLevel(getEnergyLevel() + 25);
        setHappinessLevel(getHappinessLevel() + 8);
        System.out.println(name + " eats lustochku. Energy: " + getEnergyLevel() + ", Happiness: " + getHappinessLevel());
    }

    @Override
    public void sleep() {
        setEnergyLevel(getEnergyLevel() + 20);
        setHappinessLevel(getHappinessLevel() + 5);
        System.out.println(name + " sleeps standing up. Energy: " + getEnergyLevel() + ", Happiness: " + getHappinessLevel());
    }

    @Override
    public void move() {
        setEnergyLevel(getEnergyLevel() - 8);
        System.out.println(name + " stomps heavily. Energy: " + getEnergyLevel());
    }

    @Override
    public void play() {
        setEnergyLevel(getEnergyLevel() - 6);
        setHappinessLevel(getHappinessLevel() + 12);
        System.out.println(name + " sprays water while playing! Energy: " + getEnergyLevel() + ", Happiness: " + getHappinessLevel());
    }
}
