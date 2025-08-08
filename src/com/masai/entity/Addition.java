package com.masai.entity;

import com.masai.entity.MathOperation;

public class Addition implements MathOperation
{
    @Override
    public int operate(int a, int b) {
        return a + b;
    }

}
