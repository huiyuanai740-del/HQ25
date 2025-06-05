package com.threeday;

import java.util.Scanner;

public class Demo3 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("是否合格？");
        String next=input.next();
        //三要素 1初始化变量 2循环条件 3控制更改循环
        while (next.equals("否")){
            System.out.println("继续做");
            System.out.println("是否合格？");
              next=input.next();


        }
    }
}
