package com.oneday;

import java.util.Scanner;

public class Home2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("请输入4位会员卡号：");
        int id = input.nextInt();
        int id1 = id / 1000;
        int id2 = (id / 100)%10;
        int id3 = (id / 10)%10;
        int id4 = id % 10;
        int id5=id1+id2+id3+id4;

        System.out.println("会员卡号是：" + id);
        System.out.println("千位数：" + id1);
        System.out.println("百位数：" + id2);
        System.out.println("十位数：" + id3);
        System.out.println("个位数：" + id4);
        System.out.println("会员卡号8439各位数之和："+id5);


    }
}