package com.ing.zoo;

public class Lion extends Animal implements Carnivore {

    public String eatText;

    public Lion(String name) {
        super(name);
        helloText = "roooaoaaaaar";
    }

    @Override
    public void eatMeat()
    {
        say("nomnomnom thx mate");
    }



}
