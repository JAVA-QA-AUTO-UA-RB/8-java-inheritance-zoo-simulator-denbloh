package com.zoo.species;

import com.zoo.animals.Mammal;

public class Elephant extends Mammal {

    public Elephant (String name, int age, double weight, int energyLevel, String furColor) {
        super (name, age, weight, energyLevel, furColor);
    }

    @Override
    public void makeSound() {
        setHappinessLevel(getHappinessLevel() - 5);
        System.out.println(name + " trumpets: Truuu Laa Laa! (Happiness: " + getHappinessLevel() + ")");
    }

    public void spraySelf() {
        setHappinessLevel(getHappinessLevel() + 12);
        System.out.println(name + " sprays itself with water! Pffff:) (Happiness: " + getHappinessLevel() + ")");
    }
}
