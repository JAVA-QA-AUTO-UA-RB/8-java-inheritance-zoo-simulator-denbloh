package com.zoo.species;

import com.zoo.animals.Mammal;
import com.zoo.interfaces.IPlayable;

public class Lion extends Mammal implements IPlayable {

    public Lion(String name, int energyLevel, String furColor) {
        super(name, energyLevel, furColor);
    }

    @Override
    public void makeSound() {
        setHappinessLevel(getHappinessLevel() + 10);
        System.out.println(name + " roars: Grrrr! (Happiness: " + getHappinessLevel() + ")");
    }

    @Override
    public void eat() {
        setEnergyLevel(getEnergyLevel() + 20);
        setHappinessLevel(getHappinessLevel() + 10);
        System.out.println(name + " eats myasko. Energy: " + getEnergyLevel() + ", Happiness: " + getHappinessLevel());
    }

    @Override
    public void sleep() {
        setEnergyLevel(getEnergyLevel() + 30);
        setHappinessLevel(getHappinessLevel() + 5);
        System.out.println(name + " sleeps peacefully, zzzz-zzz.. Energy: " + getEnergyLevel() + ", Happiness: " + getHappinessLevel());
    }

    @Override
    public void move() {
        setEnergyLevel(getEnergyLevel() - 10);
        System.out.println(name + " runs swiftly! Energy: " + getEnergyLevel());
    }

    @Override
    public void play() {
        setEnergyLevel(getEnergyLevel() - 5);
        setHappinessLevel(getHappinessLevel() + 15);
        System.out.println(name + " plays by chasing its tail! Energy: " + getEnergyLevel() + ", Happiness: " + getHappinessLevel());
    }
}
