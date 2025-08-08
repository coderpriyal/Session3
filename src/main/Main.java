package main;

import com.masai.entity.*;
import com.masai.enums.Day;
import com.masai.enums.Order;
import com.masai.enums.OrderStatus;
import com.masai.enums.Status;
import utils.AnimalUtils;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {


//        com.masai.entity.Animal an = new com.masai.entity.Animal();
//        com.masai.entity.Cat cat = new com.masai.entity.Cat("Pillu");
////        an.setName("Hello");
////        an.eat();
////        an.play();
////        an.Makenoise();
////        an.sleep();
//        cat.jump();
//        cat.Makenosie();
//
////        com.masai.entity.Cat c = (com.masai.entity.Cat)an;
////        c.jump();
//
//        String s = "Hello";
//        String ss = s.concat("Mr");
//        System.out.println(ss);
//        System.out.println(s);
//        String sss = new String("Bye");
//        System.out.println(sss);
//
//        if(s == ss)
//        {
//            System.out.println("Nice");
//        }
//        else if(s == ss)
//        {
//            System.out.println("Not bad");
//        }
//        else{
//            System.out.println("Bad");
//        }
//
//        int[] marks = new int[5];
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter 5 integer values: ");
//        for(int i = 0 ; i<5;i++)
//        {
//            marks[i] = sc.nextInt();
//        }
//        System.out.println("Entered elements are: ");
//        for(int element: marks)
//        {
//            System.out.println(element);
//        }
//
//        int[][] matrix = new int[3][3];
//        matrix[0][1] = 5;
//
//        for (int i = 0; i < 3; i++) {
//            for (int j = 0; j < 3; j++) {
//                System.out.print(matrix[i][j] + " ");
//            }
//            System.out.println();
//        }
//
//        com.masai.entity.Dog d = new com.masai.entity.Dog("Dodo");
//        com.masai.entity.Cat c = new com.masai.entity.Cat("Jillu");
//
//        AnimalUtils util = new AnimalUtils();
//        Parrot p = new Parrot("Pikku");
//        util.addAnimal(p);
//        util.addAnimal(c);
//
//        /**
//         * Hello
//         */
//        Parrot p = new Parrot("Meethu");
//        p.fly();
//        p.eat();
//        p.Makenoise();

//        Varags.addnumbers(10, 20, 30, 40, 50);
//
//
//        Day today = Day.MONDAY;
//        switch (today)
//        {
//            case MONDAY:
//                System.out.println("Start of the week.");
//                break;
//            case FRIDAY:
//                System.out.println("End of the week");
//                break;
//            default:
//                System.out.println("Enjoy!!!");
//
//        }
//        Order STAT = new Order(12, OrderStatus.SHIPPED);
//        STAT.printStatus();

//        Status s = Status.SUCCESS;
//        System.out.println("Status: " + s);
//        System.out.println("Code: " + s.getCode());

        MathOperation add = new Addition();
        MathOperation sub = new Subtraction();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 2 numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Addition: " + add.operate(a, b));
        System.out.println("Subtraction: " + sub.operate(a, b));

    }



}