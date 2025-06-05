package com.twoday;
import java.util.Scanner;
public class Demo4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("请输入4为会员号：");
        int hun = input.nextInt();
        int random=(int)(Math.random()*10);
        int a=(hun/100)%100;
        if(a==random){
            System.out.println("你是幸运客户");

        }else{
            System.out.println("谢谢");

        }

    }
}