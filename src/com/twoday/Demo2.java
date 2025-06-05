package com.twoday;
import java.util.Scanner;
public class Demo2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("请输入学员成绩：");
        int cj =input.nextInt();
        if(cj>=80){
            System.out.println("良好");

        }
        else if(cj>60){
            System.out.println("中等");
        }
        else{
            System.out.println("啥也不是");
        }

    }
}
