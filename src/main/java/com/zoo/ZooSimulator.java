package com.zoo;

import com.zoo.animals.Animal;
import com.zoo.interfaces.IPlayable;
import com.zoo.species.*;
import com.zoo.zookeeper.ZooKeeper;


public class ZooSimulator {
    public static void main(String[] args) {


        Lion lion = new Lion("Simba", 60, "Golden");
        Elephant elephant = new Elephant("Slonuk", 70, "Gray");
        Eagle eagle = new Eagle("Muwolov", 50, 2.3);
        Penguin penguin = new Penguin("Dzyobokrul", 55, 0.8);


        ZooKeeper keeper = new ZooKeeper("Denys");

        System.out.println ("Let's start the day at the Zoo!");
        System.out.println("We need to feed all animals");
        keeper.feedAnimal(lion);
        keeper.feedAnimal(eagle);
        keeper.feedAnimal(penguin);
        keeper.feedAnimal(elephant);

        System.out.println("\nMidday Activities");
        lion.move();
        elephant.move();
        eagle.uniqueBirdAction();
        penguin.uniqueBirdAction();

        System.out.println("\nIt's Playtime!");
        IPlayable[] playables = {lion, elephant, eagle, penguin};
        for (IPlayable p : playables) {
            keeper.playWithAnimal(p);
        }

        System.out.println("\nAnimal states check:");
        Animal[] animals = {lion, elephant, eagle, penguin};
        for (Animal a : animals) {
            keeper.checkAnimalEnergy(a);
            keeper.checkAnimalHappiness(a);
        }

        System.out.println("\nZoo Day Summary:");
        for (Animal a : animals) {
            a.displayInfo();
        }
    }
}
