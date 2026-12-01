package com.ing.zoo;

import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

public class Zoo {
    public static void main(String[] args)
    {

        Lion henk = new Lion("henk");
        Hippo elsa = new Hippo("elsa");
        Pig dora = new Pig("dora");
        Tiger wally = new Tiger("wally");
        Zebra marty = new Zebra("marty");
        Monkey boots = new Monkey("boots");
        Otter otts = new Otter("otts");

        List<Animal> animals = new ArrayList<>();
        animals.add(henk);
        animals.add(elsa);
        animals.add(dora);
        animals.add(wally);
        animals.add(marty);
        animals.add(boots);
        animals.add(otts);

        Scanner scanner = new Scanner(System.in);
        System.out.print("Voer uw command in: ");

        String input = scanner.nextLine();

        switch (input) {
            case "hello":
                helloAll(animals);
                break;

            case "give leaves":
                eatLeaves(animals);
                break;

            case "give meat":
                eatMeat(animals);
                break;

            case "perform trick":
                doesTrick(animals);
                break;

            default:
                if (input.startsWith("hello ")) {
                    String name = input.substring("hello".length()).trim();
                    helloOne(animals, name);
                } else {
                    System.out.println("Unkown command: " + input);
                }
        }

    }

    public static void helloAll(List<Animal> animals){
        for (Animal animal : animals){
            animal.sayHello();
        }
    }

    public static void helloOne(List<Animal> animals, String name){
        for(Animal animal : animals){
            if(animal.name.equalsIgnoreCase(name)){
                animal.sayHello();
                return;
            }
        }
        System.out.println("No animal found with that name," + name);
    }


    public static void eatLeaves(List<Animal> animals) {
        for (Animal animal : animals) {
            if (animal instanceof Herbivore) {
                ((Herbivore) animal).eatLeaves();
            }
        }
    }

    public static void eatMeat(List<Animal> animals) {
        for (Animal animal : animals) {
            if (animal instanceof Carnivore) {
                ((Carnivore) animal).eatMeat();
            }
        }
    }

    public static void doesTrick(List<Animal> animals) {
        for (Animal animal: animals) {
            if (animal instanceof Trick) {
                ((Trick) animal).performTrick();
            }
        }
    }


}
