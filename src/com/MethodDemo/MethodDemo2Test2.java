package com.MethodDemo;

public class MethodDemo2Test2 {
    //需求 求园的面积
    //目标 根据需求 来使用无参还是带参的方法
    public static void main(String[] args) {
        getArea(3);
    }
    //1.我要干嘛？ 求园的面积
    //2.干这件事情 需要什么才能完成？ 园的半径的平方
    public static void getArea(double radius){
        double result=radius*radius*3.14;
        System.out.println(result);

    }
}
