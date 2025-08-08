package com.masai.entity;

public class Dog extends Animal {
    public Dog(){}
    public Dog(String name)
    {
        super(name);
    }
    @Override
    public void Makenoise()
    {
        System.out.println(getName() + " is making noise");
    }
    @Override
    void eat()
    {
        System.out.println(getName() + " is eating pedigree");
    }

    public void jump()
    {
        System.out.println(getName() + " is jumping on the bed. ");
    }
}
