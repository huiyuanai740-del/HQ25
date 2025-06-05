package com.review;

import java.util.Scanner;

public class Demo8 {
    public static void main(String[] args) {
        //根据用户输入的名称 查找该用户是否在数组中
        String[]names={"张三","李四","王五"};
        //创建控制台对象
        boolean isok=true;
        while (isok) {
            Scanner scanner=new Scanner(System.in);
            //提示用户输入名称
            System.out.println("请输入用户名称：");
            String name = scanner.next();
            //循环数组
            for (int i = 0; i <names.length ; i++) {
                if(name.equals(names[i])){
                    //查找该用户是否在数组中
                    System.out.println("该用户存在");
                    return;//不想程序往下进行用return break是跳出当前循环
                }
            }
            System.out.println("该用户不存在");
            System.out.println("是否继续查询？");
            String next=scanner.next();
            if(next.equals("否")){
                isok=false;
            }
        }
    }
}
