package com.twoday;
import java.util.Scanner;
public class Demo1 {
    public static void main(String[] args) {
        int age1=12;
        int age2=13;
         String sex="男";
         //关系运算符
        System.out.println(age1>age2);
        System.out.println(age1<age2);
        System.out.println(age1==age2);
        System.out.println(age1>age2);
        System.out.println(age1!=age2);
        //逻辑运算符
        System.out.println((age1>age2 && sex=="男"));
        System.out.println((age1>age2) || sex=="男");
        System.out.println(!(age1>age2 || sex=="男"));
        //条件运算符
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入年龄：");
        int age =scanner.nextInt();
        String num =age > 18?"我成年了":"我没有成年";
        System.out.println(num);



    }
}
