package com.zoo;

import com.zoo.animals.Mammal;
import com.zoo.species.*;
import com.zoo.zookeper.*;

public class ZooSimulator {

    public static void main(String[] args) {

        // Створіть кілька об'єктів різних тварин (лев, орел, пінгвін, слон), задавши їх унікальні параметри.
        Lion lion = new Lion("Simba", 5, 190, 60, "Golden");
        Elephant elephant = new Elephant("Slonuk", 10, 1200, 80, "Gray");
        Eagle eagle = new Eagle("Muwolov", 4, 6.5, 70, 2.1);
        Penguin penguin = new Penguin("Dzyobokrul", 3, 15, 50, 0.6);

        // Створіть об'єкт ZooKeeper і прив'яжіть його до зоопарку.
        ZooKeeper keeper = new ZooKeeper ("Denys");

        // Додайте логіку, яка представляє типові події дня в зоопарку:
        System.out.println ("Let's start the day at the Zoo!");
        // - Годування тварин: використання методу feedAnimal().
        System.out.println ("We need to feed all animals");
        keeper.feedAnimal (lion);
        keeper.feedAnimal (eagle);
        keeper.feedAnimal (penguin);

        // Симулюйте зміну стану тварин (наприклад, втома після грається, зростання енергії після їжі).
        System.out.println("\nMidday Activities");
        lion.hunt();
        elephant.spraySelf();
        eagle.fly();
        penguin.fly();

        // - Гра з тваринами: використання методу playWithAnimal().
        System.out.println("\nEvening Playtime");
        keeper.playWithAnimal (lion);
        keeper.playWithAnimal (penguin);
        keeper.playWithAnimal (elephant);
        keeper.playWithAnimal (eagle);

        // - Перевірка рівня енергії тварин: використання методу checkAnimalEnergyLevel().
        System.out.println("\nEnergy Check");
        keeper.checkAnimalEnergyLevel (lion);
        keeper.checkAnimalEnergyLevel (elephant);
        keeper.checkAnimalEnergyLevel (eagle);
        keeper.checkAnimalEnergyLevel (penguin);

        // Виведіть фінальні результати та стани тварин наприкінці дня.
        System.out.println("\nZoo Day Summary");
        lion.displayInfo();
        elephant.displayInfo();
        eagle.displayInfo();
        penguin.displayInfo();
    }

}
