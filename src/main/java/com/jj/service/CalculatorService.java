package com.jj.service;

public class CalculatorService {


    public static int  product(int a,int b){
        return a*b;
    }

    public static int add(int a, int b){
        return a+b;
    }

    public static int sum(int ...numbers){
       int sum =0;
        for(int i :numbers)
        {
            sum = sum+i;
        }
        return sum;
    }


}
