package com.ing.zoo;

public class Monkey extends Animal implements Herbivore {
    public String eatText;

    public Monkey(String name){
        super(name);
        helloText = "swings";
    }

    @Override
    public void eatLeaves(){
        say("nomnonom some tasty leaves in the tree");
    }

}
