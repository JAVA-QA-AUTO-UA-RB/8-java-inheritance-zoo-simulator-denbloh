package com.zoo.zookeeper;

import com.zoo.animals.Animal;
import com.zoo.interfaces.IEatable;
import com.zoo.interfaces.IPlayable;


public class ZooKeeper {
    private String name;

    public ZooKeeper(String name) {
        this.name = name;
    }

    public void feedAnimal(IEatable animal) {
        System.out.println(name + " is feeding an animal...");
        animal.eat();
    }

    public void playWithAnimal(IPlayable animal) {
        System.out.println(name + " is playing with animal...");
        animal.play();
    }

    public void checkAnimalEnergy(Animal animal) {
        int energy = animal.getEnergyLevel();
        String status = (energy <= 30) ? "Low" : (energy <= 70) ? "Medium" : "High";
        System.out.println(animal.getName() + " - Energy level: " + energy + " (" + status + ")");
    }

    public void checkAnimalHappiness(Animal animal) {
        int happiness = animal.getHappinessLevel();
        String mood = (happiness <= 30) ? "Sad" : (happiness <= 70) ? "Content" : "Happy";
        System.out.println(animal.getName() + " - Happiness level: " + happiness + " (" + mood + ")");
    }
}
