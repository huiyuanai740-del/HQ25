package com.review;
//基本数据类型不改变原来的值 （把原来整型的数值变成13后 并赋值给新的变量age1 但原来的整型变量age不会发生改变）
public class Demo4 {
    public static void main(String[] args) {
        //自己赋值的数值
        int age=12;
        //方法接收的数值
        int age1=getAge(age);
        System.out.println(age);
        System.out.println(age1);


    }
    //把方法中参数的值改变后在重新赋给一个变量 原来的值不会发生改变
    public static int getAge(int age){
        age++;
        return age;
    }
}
