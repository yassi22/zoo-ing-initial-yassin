package com.ing.zoo;

import java.util.Random;

public class Zebra extends Animal implements Herbivore {
    public String eatText;
    public String trick;

    public Zebra(String name) {
        super(name);
        helloText = "zebra zebra";
    }

    @Override
    public void eatLeaves()
    {
        say("munch munch zank yee bra");
    }
}
