package com.MethodDemo;

public class MethodDemo2Test1 {
    //需求 定义一个方法 求长方形的周长
    //目标 选择无参方法还是带参数的方法
    public static void main(String[] args) {

        getLength(12,13);
    }
    //1.我要干嘛？ 求长方形的周长
    //2.我做这件事情需要什么来完成？ 长和宽
    public static  void  getLength(double len,double width){
        double result=(len+width)*2;
        System.out.println(result);

    }


}
