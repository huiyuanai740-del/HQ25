package com.arrayDemo;

import java.util.Scanner;

public class arrayDemo5 {
    public static void main(String[] args) {
        int[] ages = new int[5];
        Scanner input = new Scanner(System.in);
        System.out.println("开始录入成绩");
        //把输入的成绩遍历 赋值给数组
        for (int i = 0; i < 5; i++) {
            System.out.print("请输入第" + (i + 1) + "的课程的成绩\t");
            double v = input.nextDouble();
            ages[i] = (int) v;
        }
//        for (int i = 0; i < ages.length; i++) {
//            System.out.print(ages[i] + " ");}
        //
            double sum = 0;
            for (int i1 = 0; i1 < ages.length; i1++) {
                sum += ages[i1];

            }
            System.out.println("这5门成绩的平均值" + (sum / ages.length));


        }


    }

