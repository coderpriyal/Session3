package utils;

import com.masai.entity.Animal;
import com.masai.entity.Cat;
import com.masai.entity.Dog;
import com.masai.entity.Parrot;

public class AnimalUtils {
    public void addAnimal(Animal animal)
    {
        System.out.println("com.masai.entity.Animal added - " +  animal.getName());
        animal.Makenoise();

        if(animal instanceof Cat)
        {
            Cat cat = (Cat)animal;
            cat.jump();
        }
        else if(animal instanceof Dog)
        {
            Dog dog = (Dog)animal;
            dog.play();
        }
        else if(animal instanceof Parrot)
        {
            Parrot p = (Parrot)animal;
            p.fly();
        }
    }
}
