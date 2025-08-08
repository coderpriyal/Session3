package com.masai.entity;

public class Ostrich extends Bird{
    public Ostrich(){}
    public Ostrich(String name)
    {
        super(name);
    }

    @Override
    public void fly() {
        System.out.println(getName() + "does not fly ");
    }
}
