package com.masai.entity;

import java.lang.Integer;

public class Test
{
    public static void main(String[] args) {
        int sum = 0;
        for(String arg: args)
        {
            sum += Integer.parseInt(arg);
        }
        System.out.println("Sum: " + sum);
    }
}
