package com.oneday;

import java.util.Scanner;

public class Home1 {
    public static void  main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("这个同学的姓名是：");
        String name=input.next();
        System.out.println("年龄：");
        int age=input.nextInt();
        System.out.println("工作了几年");
        int age1=input.nextInt();
        System.out.println("做过几个项目");
        int num=input.nextInt();
        System.out.println("技术方向是：");
        String skill=input.next();
        System.out.println("兴趣爱好是：");
        String like=input.next();
        System.out.println("这个同学的姓名是："+name+"\n年龄是："+age+"\n工作了"+age1+"年"+"\n做过了"+num+"个项目"+"\n技术方向是:"+skill+"\n兴趣爱好是："+like);
    }
}
