package com.fourday;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Demo2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        List<User> users = new ArrayList<>(); // 存储所有注册用户
        boolean running = true;

        System.out.println("***欢迎进入hq25点餐系统***");

        while (running) {
            System.out.println("请选择操作：1登录 2注册 3退出");
            int choice = input.nextInt();
            input.nextLine(); // 消耗换行符

            switch (choice) {
                case 1:
                    handleLogin(input, users); // 方法的调式
                    break;
                case 2:
                    handleRegister(input, users); // 注册逻辑
                    break;
                case 3:
                    System.out.println("欢迎再次光临");
                    running = false;
                    break;
                default:
                    System.out.println("无效选择，请重新输入");
            }
        }
        input.close();
    }

    private static void handleLogin(Scanner input, List<User> users) {
        System.out.println("**欢迎来到登录界面**");
        System.out.print("请输入用户名：");
        String username = input.nextLine();
        System.out.print("请输入密码：");
        String password = input.nextLine();

        boolean success;
        if (users.stream().anyMatch(u -> u.username.equals(username) && u.password.equals(password))) success = true;
        else success = false;

        if (success) {
            System.out.println("登录成功！");
            handleMainMenu(input); // 登录后菜单
        } else {
            System.out.println("用户名或密码错误");
        }
    }

    private static void handleRegister(Scanner input, List<User> users) {
        while (true) {
            System.out.println("**欢迎来到注册界面**");
            System.out.print("请输入用户名：");
            String username = input.next();

            if (users.stream().anyMatch(u -> u.username.equals(username))) {
                System.out.println("用户名已存在，请重新输入！");
                continue;
            }

            System.out.print("请输入密码：");
            String password = input.next();

            User newUser = new User();
            newUser.username = username;
            newUser.password = password;
            users.add(newUser);
            System.out.println("注册成功！");

            System.out.print("是否继续注册？（是/否）：");
            String choice = input.next();
            if (!choice.equals("是")) break;
        }
    }
    private static void handleMainMenu(Scanner input) {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("请选择操作：1点餐 2评价 3退出");
            int choice = input.nextInt();
            input.nextLine(); // 消耗换行符

            switch (choice) {
                case 1:
                    System.out.println("点餐功能正在开发中...");
                    break;
                case 2:
                    System.out.println("评价功能正在开发中...");
                    break;
                case 3:
                    System.out.println("退出登录");
                    inMenu = false;
                    break;
                default:
                    System.out.println("无效选择，请重新输入");
            }
        }
    }
}
