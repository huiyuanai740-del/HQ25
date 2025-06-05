package com.MethodDemo;

import java.util.Scanner;

public class MethodDemo5 {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("请输入用户名编号：");
        int id=input.nextInt();
        System.out.println("请输入用户名：");
        String name=input.next();
        System.out.println("请输入密码：");
        String passwrod=input.next();
        System.out.println("请输入年龄：");
        int age=input.nextInt();
        //第一次导入一个User类 变量是user
        User user=new User();
        user.id=id;//把外部接收的值输给这个自定义的类中的变量user中 user中就会有外部输入的值
        user.age=age;
        user.name=name;
        user.password=passwrod;
      //把重新定义的变量user实参中的值调式出来输给方法定义中的形参
        addUser(user);



    }
    public static void addUser(User user1){//user1这个变量接收main方法中调式的user的值
                                          //user1就单纯是个中间变量 来接收外部数值再赋值给方法中的user中 int age
        User user=new User();//第二次导入User类 创建两个变量为user和user1
                             //user1作为形参来接收方法调式的值 user来吧这个值存起来
        user.password=user1.password;//再把第一次导入User类的user1变量的值赋给第二此导入的User类中的user中储存起来
        user.name=user1.name;
        user.age=user1.age;
        user.id=user1.id;
        System.out.println("我的名字叫做"+user.name+"年龄是"+user.age);

    }


}
