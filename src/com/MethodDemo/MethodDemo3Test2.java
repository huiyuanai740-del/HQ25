package com.MethodDemo;
//计算年度季度总额
public class MethodDemo3Test2 {
    public static void main(String[] args) {
       int sum1= getSum(20,30,40);
        int sum2= getSum(20,30,40);
        int sum3= getSum(20,30,40);
        int sum=sum1+sum2+sum3;
        System.out.println(sum);

    }
    public  static int getSum(int num1,int num2,int nun3){
        int result=num1+num2+nun3;
        return result;

    }
}

