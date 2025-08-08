package com.masai.entity;

public abstract class Bird extends Animal {
    public Bird(){}
    public Bird(String name)
    {
        super(name);
    }
    @Override
    public void Makenoise()
    {
        System.out.println(getName() + " is making noise");
    }
    @Override
    public void eat()
    {
        System.out.println(getName() + " is eating");
    }

    public void hasBeak()
    {
        System.out.println(getName() + " has  BEAK ");
    }
    public abstract void fly();

}
