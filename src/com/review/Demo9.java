package com.review;

import java.util.Scanner;

public class Demo9 {
    //输入五个学生的成绩 并判断里面的最大值
    public static void main(String[] args) {
        //创建一个数量为5的数组
        double[] arr = new double[5];
        //输入五个学生成绩
        Scanner scanner=new Scanner(System.in);
        //循环输入的成绩并把成绩存到数组中 循环五次 因为要输入五个成绩
        for (int i = 0; i <5 ; i++) {
            System.out.print("请输入第"+(i+1)+"的成绩：");
            double v=scanner.nextDouble();
            //将输入的成绩存入数组中
            arr[i]=v;
        }
        System.out.println("-------------");
        //打印存入的成绩
        for (int i = 0; i <arr.length ; i++) {
            System.out.print(arr[i]+",");
        }
        //取出最大值
        double max=arr[0]; //先确定数组中的一个最大值
        for (int i = 1; i <arr.length ; i++) {
            if(arr[i]>max){  //用数组中的每一个值来和事先确定的max进行对比
                max=arr[i]; //满足条件就重新赋值max
            }
        }
        System.out.println("\n");
        System.out.println(max);
    }
}
