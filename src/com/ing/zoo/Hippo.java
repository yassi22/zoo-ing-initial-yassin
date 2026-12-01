package com.ing.zoo;

public class Hippo extends Animal implements Herbivore {

    public String eatText;

    public Hippo(String name) {
        super(name);
        helloText = "splash";
    }

    @Override
    public void eatLeaves()
    {
        say("munch munch lovely");
    }
}
