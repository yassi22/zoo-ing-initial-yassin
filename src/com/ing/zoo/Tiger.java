package com.ing.zoo;

import java.util.Random;

public class Tiger extends Animal implements Carnivore, Trick {
    public String eatText;
    public String trick;

    public Tiger(String name)
    {
        super(name);
        helloText = "rraaarww";
    }

    @Override
    public void eatMeat()
    {
        say("nomnomnom oink wubalubadubdub");
    }

    @Override
    public void performTrick()
    {
        Random random = new Random();
        int rnd = random.nextInt(2);
        if(rnd == 0)
        {
            trick = "jumps in tree";
        }
        else
        {
            trick = "scratches ears";
        }
        System.out.println(trick);
    }
}
