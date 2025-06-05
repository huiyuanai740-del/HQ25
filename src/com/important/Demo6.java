package com.important;
import com.sun.deploy.security.SelectableSecurityManager;

import java.util.Scanner;
public class Demo6 {
    public static void main(String[] args) {
        User[] users = new User[5];
        Menus[] menus = new Menus[5];
        //餐袋
        CatMenus catMenus = new CatMenus();

        Menus menus1 = new Menus();
        menus1.id = 1;
        menus1.mPrice = 12.5;
        menus1.mName = "丝瓜汤";
        menus1.count = 10;

        Menus menus2 = new Menus();
        menus2.id = 2;
        menus2.mPrice = 8;
        menus2.mName = "紫菜汤";
        menus2.count = 10;

        Menus menus3 = new Menus();
        menus3.id = 3;
        menus3.mPrice = 11;
        menus3.mName = "炒土豆";
        menus3.count = 10;

//    将新定义的menus类储存在数组中
        menus[0] = menus1;
        menus[1] = menus2;
        menus[2] = menus3;

//        menus1.id=(int)Math.floor(Math.random());
        boolean isflag = true;
        while (isflag) {
            System.out.println("请输入你要的操作：1注册 2登入 3退出");
            Scanner scanner = new Scanner(System.in);
            int i = scanner.nextInt();
            switch (i) {
                case 1:
                    boolean isok = true;
                    while (isok) {
                        System.out.println("欢迎来到注册界面！！！");
                        System.out.println("请输入用户名：");
                        String name = scanner.next();
                        System.out.println("请输入密码：");
                        String password = scanner.next();
                        User user = new User();
                        user.name = name;
                        user.password = password;
                        boolean b = checkname(name, users);
                        if (b) {
                            boolean b1 = adduser(user, users);
                            if (b1) {
                                System.out.println("是否继续注册（是/否）");
                                String next = scanner.next();
                                if (next.equals("否")) {
                                    isok = false;
                                    System.out.println("退出注册界面！！！");
                                }
                            } else {
                                System.out.println("储存空间已经满了！！！");
                            }
                        } else {
                            System.out.println("用户名已经重复了！！！");
                        }
                    }
                    break;
                case 2:
                    System.out.println("欢迎来到登入界面！！！");
                    System.out.println("请输入用户名：");
                    String name = scanner.next();
                    System.out.println("请输入密码：");
                    String password = scanner.next();
                    //登入成功 返回true 来执行if
                    boolean b3 = login(name, password, users);
                    if (b3) {
                        System.out.println("登入成功！！！");
                        //用布尔类型来创建循环
                        boolean b4 = true;
                        while (b4) {
                            System.out.println("请选择你要的操作：1点餐 2打印菜袋 3付款 4查看订单 5评价 6退出");
                            int i2 = scanner.nextInt();
                            //用switch 来选择操作
                            switch (i2) {
                                case 1:
                                    //调用菜品展示的方法
                                    boolean isf = true;
                                    while (isf) {
                                        showMenus(menus);
                                        System.out.println("请选择你要的菜品编号：");
                                        int mid = scanner.nextInt();
                                        //验证菜品是否在菜单中
                                        boolean b5 = checkmenus(menus, mid);
                                        //正常点餐
                                        // 1.4):创建餐袋
                                        //1.5):验证点餐的菜品是否在餐袋中
                                        //老菜和新菜
                                        if (b5) {
                                            //根据菜品编号取出菜单的菜
                                            //取出来的菜给了men
                                            //现在这个men变量中储存了我们在数组中选择的菜
                                            Menus men = getmenus(mid, menus);
                                            //这个菜储存过了 所以是老菜
                                            if(men !=null){
                                                //验证的菜品在餐袋中 为老菜
                                                //1.5):验证点餐的菜品是否在餐袋中
                                                boolean b6 = checkcatmenus(catMenus, mid);
                                                if(b6){
                                                    //老菜
                                                    //把菜放到餐袋中
                                                    addMenuCat(men,catMenus,0);
                                                    System.out.println("储存老菜");
                                                }else {
                                                    //验证的菜品不在餐袋中 为新菜
                                                    //新菜
                                                    addMenuCat(men,catMenus,1);
                                                    System.out.println("储存新菜");
                                                }
                                            }else{
                                                System.out.println("你获取的菜不在菜单中！");
                                            }
                                            System.out.println("是否继续点餐？（是，否）");
                                            String next = scanner.next();
                                            if(next.equals("否")){
                                                isf=false;
                                            }
                                        } else {
                                            System.out.println("没有当前菜品");
                                        }
                                    }
                                    break;
                                case 2:
                                    System.out.println("打印餐袋");
                                    showcatmenus(catMenus.menus);
                                    break;
                                case 3:
                                    break;
                                case 4:
                                    break;
                                case 5:
                                    break;
                                case 6:
                                    b4 = false;
                                    break;
                            }
                        }
                    } else {
                        System.out.println("登入失败！！！");
                    }
                    break;
                case 3:
                    System.out.println("你已经退出系统！！！");
                    isflag = false;
            }
        }
    }
    public static  void showcatmenus(Menus[]menus){
        System.out.println("编号\t\t\t菜名\t\t\t价格\t\t\t库存");
        for (int i = 0; i <menus.length ; i++) {
            if(menus[i]!=null){
                System.out.println(menus[i].id+"\t\t\t"+menus[i].mName+"\t\t\t"+menus[i].mPrice+"\t\t\t"+menus[i].count+"\t\t\t");
            }
        }
    }
    public static void addMenuCat(Menus menus,CatMenus catMenus,int type ){
        if(type==0){
            for (int i = 0; i <catMenus.menus.length ; i++) {
                if(catMenus.menus[i]!=null && catMenus.menus[i].id==menus.id){
                    catMenus.menus[i].sumCount++;
                }
            }
        }else {
            for (int i = 0; i <catMenus.menus.length ; i++) {
                if (catMenus.menus[i] == null) {
                    catMenus.menus[i] = menus;
                    catMenus.menus[i].sumCount++;
                }
            }
        }
          }

    //根据菜品编号取出菜单的菜
    //把菜从数组中取出来 赋值给自己定义的Menus类中的men变量中
    //返回自己定义的Menus类型的方法
        public  static Menus getmenus (int mid, Menus[] menus){
            for (int i = 0; i < menus.length; i++) {
                if (menus[i] != null && menus[i].id == mid) {
               return menus[i];
                }
            }
            return null;
        }
        //验证菜品是否在餐袋中
        public static boolean checkcatmenus (CatMenus catMenus,int mid){
            for (int i = 0; i < catMenus.menus.length; i++) {
                if (catMenus.menus[i] != null && catMenus.menus[i].id == mid) {
                    return true;
                }
            }
            return false;
        }
        //验证菜品是否在菜单中
        public static boolean checkmenus (Menus[]menus,int mid){
            for (int i = 0; i < menus.length; i++) {
                //数组不能为空
                if (menus[i] != null && menus[i].id == mid) {
                    return true;
                }
            }
            return false;
        }
        public static void showMenus (Menus[]menus){
            System.out.println("编号\t\t\t价格\t\t\t\t名字\t\t\t\t数量");
            for (int i = 0; i < menus.length; i++) {
                if (menus[i] != null) {
                    System.out.println(menus[i].id + "\t\t\t" + menus[i].mPrice + "\t\t\t" + menus[i].mName + "\t\t\t" + menus[i].count);
                }
            }

        }
        public static boolean checkname (String name, User[]users){
            for (int i = 0; i < users.length; i++) {
                if (users[i] != null && users[i].name.equals(name)) {
                    return false;
                }
            }
            return true;
        }
        public static boolean adduser (User user, User[]users){
            for (int i = 0; i < users.length; i++) {
                if (users[i] == null) {
                    users[i] = user;
                    return true;
                }
            }
            return false;
        }
        public static boolean login (String name, String password, User[]users){
            for (int i = 0; i < users.length; i++) {
                if (users[i] != null && users[i].name.equals(name)) {
                    return true;
                }
            }
            return false;
        }
    }
