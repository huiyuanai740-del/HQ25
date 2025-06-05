package com.important;

import com.sun.jmx.snmp.SnmpUnknownAccContrModelException;
import com.sun.org.apache.xpath.internal.objects.XNull;

import javax.jws.soap.SOAPBinding;
import java.util.Scanner;

public class Demo3 {
    //完成注册,登录
    /*业务：
     * 1：可以注册多个人
     * 2：需要验证用户名是否重复，如果重复，不能注册。
     *       1)怎么验证，2)注册用户放在数组中空的位置
     * 3：并用注册用户完成登录
     * */
    public static void main(String[] args) {

        //存储用户的容器

        User[] users = new User[5];
        boolean isflag = true;
        while (isflag) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("请选择你要的操作：1登入  2注册");
            int i = scanner.nextInt();
            //循环注册和登入这个两个程序的执行
            //循环多次注册的程序 这个循环只在case1里面
            switch (i) {
                case 1:
                    boolean isok = true;
                    while (isok) {
                    System.out.println("欢迎来到注册界面！！");
                    System.out.println("请输入用户名");
                    String name = scanner.next();
                    System.out.println("请输入密码：");
                    String password = scanner.next();

                        //存储数据
                        User user = new User();
                        user.name = name;
                        user.password = password;
                        boolean b = checkName(name, users);
                        //验证用户名是否重复
                        if (b) {
                            //添加用户的数据
                            boolean b1 = adduser(user, users);
                            if (b1) {
                                System.out.println("注册成功!");
                                System.out.println("是否继续注册(是/否)");
                                String NEXT = scanner.next();
                                if (NEXT.equals("否")) {
                                    isok = false;
                                    System.out.println("退出注册");
                                }
                                //询问是否实行再次注册的操作

                            } else {
                                System.out.println("用户添加失败");
                            }
                            //用户添加数据失败的反馈
                        } else {
                            System.out.println("用户以重复");
                        }
                    }

                        break;

                        case 2:
                            System.out.println("开始登入");
                            System.out.println("请输入用户名：");
                            String name = scanner.next();
                            System.out.println("请输入密码：");
                            String password = scanner.next();
                            //登入用户的数据 并用登入的方法来验证
                            boolean login = login(name, password, users);
                            //用登入方法中返回的布尔类型的值来判断登入的情况
                            if (login) {
                                System.out.println("登入成功");
                            } else {
                                System.out.println("登入失败");
                            }
                            break;
                        case 3:
                            //结束第一个循环的位置 并且退出程序
                            isflag = false;
                            break;

                        //结束第一个循环的位置 并且退出程序


            }
        }
    }

    //验证注册用户是否重复
    //先判断数组库中的数据是否为空  再用输入的名字来和数组中的用户来比较是否相等
    public static boolean checkName(String name, User[] users) {

        //因为输入的用户名和数组中的重复 所以返回false 来终止注册的操作
        for (int i = 0; i < users.length; i++) {
            if (users[i] != null && users[i].name.equals(name)) {
                return false;
            }
        }
        return true;
        //返回true 来实现注册的操作 为添加用户数据做铺垫
    }

    //注册存储用户
//往数组中添加引用数据变量User 把变量名为user的值name和paschesword加进去
    public static boolean adduser(User user, User[] users) {
        //当数组为空时 加入用户数据 并且返回true 来实现是否继续注册
        for (int i = 0; i < users.length; i++) {
            if (users[i] ==null) {
                users[i]=user;
                return true;
            }

        }
        return false;
        //返回 false 反馈数组中的值已经满了 不能注册

    }

    //登入
    //把输入的用户名和密码 和数组中的值来比较
    public static boolean login(String name, String password, User[] users) {

        //先是判断数组的空间不能为空 来判断用户名和密码是否与数组的值是否相等
        for (int i = 0; i < users.length; i++) {
            if (users[i] != null && users[i].password.equals(password) && users[i].name.equals(name)) {
                return true;
            }

        }
        //相等就完成登入的操作 返回truel来反馈登入成功

        return false;
        //反之登入失败 返回false
    }
}

