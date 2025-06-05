package com.threeday;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Practice {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        List<User> users = new ArrayList<>(); // 存储所有注册用户
        boolean running = true;//定义名称为running的布尔类型 并对变量初始化赋值为true;

        System.out.println("***欢迎进入hq25点餐系统***");

        while (running) {
            System.out.println("请选择操作：1登录 2注册 3退出");
            int choice = input.nextInt();
            input.nextLine(); // 消耗换行符

            switch (choice) {
                case 1:
                    //方法调用语句
                    handleLogin(input,users); // 登录逻辑
                    break;
                case 2:
                    handleRegister(input,users); // 注册逻辑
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

    // 登录处理方法
    //方法声明
    private static void handleLogin(Scanner input, List<User> users) {
        System.out.println("**欢迎来到登录界面**");
        System.out.print("请输入用户名：");
        String username = input.nextLine();
        System.out.print("请输入密码：");
        String password = input.nextLine();

        // 校验用户是否存在且密码正确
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

    // 注册处理方法
    private static void handleRegister(Scanner input, List<User> users) {
        while (true) {
            System.out.println("**欢迎来到注册界面**");
            System.out.print("请输入用户名：");
            String username = input.nextLine();
            // 检查用户名是否已存在
            if (users.stream().anyMatch(u -> u.username.equals(username))) {
                System.out.println("用户名已存在，请重新输入！");
                continue;
            }
            System.out.print("请输入密码：");
            String password = input.nextLine();

            // 创建新用户并添加到列表
            User newUser = new User();
            newUser.username = username;
            newUser.password = password;
            users.add(newUser);
            System.out.println("注册成功！");

            // 询问是否继续注册
            System.out.print("是否继续注册？（是/否）：");
            String choice = input.nextLine().toUpperCase();
            if (!choice.equals("是")) break;
        }
    }
    // 登录后主菜单
    private static void handleMainMenu(Scanner input) {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n--- 主菜单 ---");
            System.out.println("请选择操作：1点餐 2评价 3退出登录");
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
