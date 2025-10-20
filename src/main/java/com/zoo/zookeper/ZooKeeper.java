package com.zoo.zookeper;

import com.zoo.animals.Animal;

public class ZooKeeper {
    private String name;

    public ZooKeeper (String name) {
        this.name = name;
    }

    public void feedAnimal (Animal animal) {
        System.out.println(name + " is feeding " + animal.getName());
        animal.eat();
    }

    public void playWithAnimal (Animal animal) {
        System.out.println(name + " is playing with " + animal.getName());
        animal.makeSound();
//        animal.setHappinessLevel(animal.getHappinessLevel() + 15);
//        System.out.println(animal.getName() + " enjoyed playing! Happiness: " + animal.getHappinessLevel());
    }

    public void checkAnimalEnergyLevel (Animal animal) {
        int energy = animal.getEnergyLevel();
        String status;
        if (energy <= 30) status = "Low";
        else if (energy <= 70) status = "Medium";
        else status = "High";

        System.out.println(animal.getName() + "'s energy level: " + energy + " (" + status + ")");
    }
}
