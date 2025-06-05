package com.oneday;

import org.omg.PortableInterceptor.SYSTEM_EXCEPTION;

import java.util.Scanner;

public class Demo6 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("请输入用户名： ");
        String name=input.next();
        System.out.println("请输入年龄： ");
        int age=input.nextInt();
        System.out.println("请输入性别： ");
        String sex=input.next();
        System.out.println("请输入爱好： ");
        String like=input.next();
        System.out.println("请输入余额： ");
        double money=input.nextDouble();
        System.out.println("我的名字叫做："+name+",年龄是："+age+",性别是："+sex+",爱好是："+like+",余额是："+money);




    }
}
