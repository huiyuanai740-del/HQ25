package com.twoday;
import java.util.Scanner;
public class EatSystem {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("￥￥￥￥￥￥欢迎来到HQ25点餐系统￥￥￥￥￥￥￥");
        System.out.println("请选择你需要的操作：1登录，2注册，3退出");
        //键盘选择操作
        int i =input.nextInt();
        //switch条件选择
        switch(i){
            case 1:
                System.out.println("*****欢迎进入登录界面*****");
                System.out.println("请输入用户名：");
                //键盘输入用户名
                String uname=input.next();
                System.out.println("请输入密码：");
                //键盘输入密码
                String password=input.next();
                //if条件和equals的应用(基本数值类型变量比较的是值 但String是常用数据类型 所以要用equals）
                if(uname.equals("admin") && password.equals("123")){
                    System.out.println("登录成功");
                    System.out.println("请选择你要的操作：1点餐 2打印菜单 3结账 4退款 5评价 6退出 ");
                    //键盘输入的操作
                    int i1=input.nextInt();
                    //switch条件
                    switch(i1){
                        case 11:
                            System.out.println("点餐");
                            break;
                        case 2:
                            System.out.println("打印菜单");
                            break;
                        case 3:
                            System.out.println("结账");
                            break;
                        case 4:
                            System.out.println("退款");
                            break;
                        case 5:
                            System.out.println("评价");
                            break;
                        case 6:
                            System.out.println("退出");
                            break;
                        default:
                    }
                }
                //登入不成功的显示 是if条件下的另一个结果
                else {
                    System.out.println("用户名或者密码不对");
                }
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }

    }
}
