package com.masai.entity;

public class Cat extends Animal {

    public Cat(){
        super();
    }
    public Cat(String name)
    {
        super(name);
    }

    @Override
    public void Makenoise() {

    }

    public void jump()
{
    System.out.println(getName() + " is jumping .... ");
}

}
