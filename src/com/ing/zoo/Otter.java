package com.ing.zoo;

public class Otter extends Animal implements Carnivore{
    public String eatText;

    public Otter(String name) {
        super(name);
        helloText = "dive";
    }

    @Override
    public void eatMeat(){
        say("nomnonom some tasty meat");
    }



}
