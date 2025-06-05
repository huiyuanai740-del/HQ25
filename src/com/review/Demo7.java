package com.review;

import java.util.Scanner;

//模拟实现用户密码管理：输入旧的用户名和密码，
// 如果正确，有
//权限更新；从键盘获取新的密码，进行更新
public class Demo7 {
    public static void main(String[] args) {
        //1：从键盘录入用户名和密码
        boolean is=true;
        while (is) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("请输入用户名：");
            String name = scanner.next();
            System.out.println("请输入密码：");
            String password = scanner.next();
            //2: 判断是否正确（用户名和密码）
            if (name.equals("admin") && password.equals("111")) {
                //3：根据判断执行不同的结果
                System.out.println("请输入新的密码：");
                String password1 = scanner.next();
                System.out.println("修改密码成功！你的新的密码是" + password1);
                is=false;
            } else {
                System.out.println("用户名和密码不匹配！你没有权限更新管理员系统！");
            }


        }
    }
}
