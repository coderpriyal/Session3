package com.masai.entity;

public class Varags {
    public static void addnumbers(int... nums)
    {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        System.out.println("Sum of numbers: " + sum);
    }
}
