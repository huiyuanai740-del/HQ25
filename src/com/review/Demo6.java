package com.review;

import java.util.Scanner;

public class Demo6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入你的年龄：");
        int age = scanner.nextInt();
        System.out.println("请输入你的性别：");
        String sex=scanner.next();
        System.out.println("请输入你的姓名：");
        String name = scanner.next();
        System.out.println("请输入你的学校：");
        String school = scanner.next();
        System.out.println("请输入你的身高：");
        double len = scanner.nextDouble();
        System.out.println("请输入你的体重：");
        float he = scanner.nextFloat();
        System.out.println("你喜欢运动吗？（true/false）");
        boolean x=scanner.hasNextBoolean();
        System.out.print("你的年龄："+age+"\t你的性别"+sex+"\t你的姓名："+name+"\t你的学校："+school+"\t你的身高:"+len+"\t你的体重:"+he+"\t是否喜欢运动？"+x);
    }
}
