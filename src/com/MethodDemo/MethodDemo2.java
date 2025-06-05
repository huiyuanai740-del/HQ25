package com.MethodDemo;
//带参数的方法定义和调用
//public static void 方法名(形参){}
//方法名(实参);
//形参：全称形式参数 是指方法定义中的参数
//实参：全称实际参数 方法调用中的参数

public class MethodDemo2 {
    public static void main(String[] args) {
        method(1,2);

    }
    public  static  void  method(int num1,int num2){
        int result=num1+num2;
        System.out.println(result);

    }
}
