package com;
import java.util.Scanner;
public class Test {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("****欢迎来到HQ25点餐系统****");
        System.out.println("请选择你要的操作：1登入 2注册 3退出");
        int a = input.nextInt();
        switch (a) {
            case 1:
                System.out.println("**欢迎进入登录界面**");
                System.out.println("**请输入用户名**");
                String uName = input.next();
                System.out.println("**请输入密码**");
                String password = input.next();
                if (uName.equals("admin") && password.equals("123")) {
                    System.out.println("请选择你的操作：1点餐 2评价 3退款");
                    int b=input.nextInt();
                    switch (b){
                        case 1:
                            System.out.println("点餐");
                            break;
                        case 2:
                            System.out.println("评价");
                            break;
                        default:
                    }

                }
                else{
                    System.out.println("**用户名或密码错误**");
                    break; }
                case 2:
                        System.out.println("**欢迎进入注册界面**");
                        break;
                    case 3:
                        System.out.println("**你已退出**");
                        break;
            default:

        }
        }

    }
