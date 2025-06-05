package com.MethodDemo;

public class MethodDemo3Test3 {
    //1，我要干嘛？求长方形的面积
    //2.需要什么？长 宽
    //3.方法的调用处 是否要继续使用方法的结果
    //如果要用 方法必须要有返回值
    //如果不用 方法可以写返回值 可以不写
    public static void main(String[] args) {
        double area1=getArea(10,20);
        double area2=getArea(22,9);
        if(area1>area2){
            System.out.println("第一个长方形的面积大");
        }else {
            System.out.println("第二个长方形的面积大");
        }
    }

    public static double getArea(double len,double width){
        double area=len*width;
        return area;

    }
}
