package com.masai.entity;

public class Parrot extends Bird implements Flyable{
    public Parrot(){}
    public Parrot(String name)
    {
        super(name);
    }

    @Override
    public void Makenoise() {
        super.Makenoise();
    }

    @Override
    public void fly() {
        System.out.println(getName() + " is flying");
    }
}
