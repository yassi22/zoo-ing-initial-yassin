package com.ing.zoo; 

public abstract class Animal {

    public String name;
    public String helloText;

    public Animal(String name){
        this.name = name;
    }

    public void sayHello(){
        System.out.println(name + ": " + helloText);
    }

    protected void say(String text) {
        System.out.println(name + ": " + text);
    }

}
