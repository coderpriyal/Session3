package com.masai.entity;
import com.masai.entity.MathOperation;

public class Math
{





    public int executeOperation(int a, int b, MathOperation operation) {

        return operation.operate(a, b);
    }

}
