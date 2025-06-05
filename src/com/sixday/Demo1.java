package com.sixday;

import java.util.Scanner;

public class Demo1 {
    public static void main(String[] args) {
        User[]users=new User[5];
        Menus[]menus=new Menus[5];
        CatMenus catMenus=new CatMenus();
        Menus menus1=new Menus();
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
        menus[0] = menus1;
        menus[1] = menus2;
        menus[2] = menus3;

        System.out.println("欢迎来到点餐系统！");
        boolean isok=true;
        while (isok) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("请输入你要的操作：1注册 2登入 3退出");
            int i = scanner.nextInt();
            switch (i) {
                case 1:
                    boolean isflag = true;
                    while (isflag) {
                        System.out.println("欢迎来到注册界面！");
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
                                System.out.println("注册成功！");
                                System.out.println("是否继续注册（是/否）");
                                String next = scanner.next();
                                if (next.equals("否")) {
                                    isflag = false;
                                }
                            } else {
                                System.out.println("注册空间已经满了 注册失败！");
                            }
                        } else {
                            System.out.println("用户名已经重复了！");
                        }
                    }


                    break;
                case 2:
                    System.out.println("欢迎来到登入界面！");
                    System.out.println("请输入用户名：");
                    String name = scanner.next();
                    System.out.println("请输入密码：");
                    String password = scanner.next();
                    boolean b=login(name,password,users);
                    if(b){
                        System.out.println("登入成功！");
                        boolean isk=true;
                        while (isk) {
                            System.out.println("请选择你要的操作：1点餐 2打印菜单 3付款 4退出");
                            int i1 = scanner.nextInt();
                            switch (i1) {
                                case 1:
                                    boolean b1 = true;
                                    while (b1) {
                                        showmenus(menus);
                                        System.out.println("请选择你要的菜品！");
                                        int mid = scanner.nextInt();
                                        boolean b2 = checkmenus(mid, menus);
                                        if (b2) {
                                            Menus men = getMenus(mid, menus);
                                            if (men != null) {
                                                boolean b3 = checkcatmenus(mid,catMenus.menus);
                                                if (b3) {
                                                    System.out.println("储存老菜");
                                                    addcatmenus(men, catMenus.menus, 0);
                                                } else {
                                                    System.out.println("储存新菜");
                                                    addcatmenus(men, catMenus.menus, 1);
                                                }
                                                System.out.println("是否继续点菜（是/否）");
                                                String next = scanner.next();
                                                if (next.equals("否")) {
                                                    b1=false;
                                                }
                                            } else {
                                                System.out.println("获取菜品失败！");
                                            }

                                        } else {
                                            System.out.println("没有当前菜品！");
                                        }
                                    }

                                    break;
                                case 2:
                                    showcatmenus(catMenus.menus);
                                    break;
                                case 3:
                                    break;
                                case 4:
                                    isk=false;
                                    break;
                            }
                        }
                    }else {
                        System.out.println("登入失败！");
                    }
                    break;
                case 3:
                    isok=false;
                    break;
            }


        }

    }
 public static void showcatmenus(Menus []menus){
    System.out.println("编号\t\t\t菜名\t\t\t价格\t\t\t数量");
    for (int i = 0; i <menus.length ; i++) {
        if(menus[i]!=null){
            System.out.println(menus[i].id+"\t\t\t"+menus[i].mName+"\t\t\t"+menus[i].mPrice+"\t\t\t"+menus[i].sumCount);
        }
    }
}
    public static void addcatmenus(Menus m,Menus[]menus,int type) {
        if (type == 0) {
            for (int i = 0; i < menus.length; i++) {
                if (menus[i] != null && menus[i].id == m.id) {
                    menus[i].sumCount++;

                }
            }
        } else {
            for (int i = 0; i < menus.length; i++) {
                if (menus[i] == null) {
                    menus[i] = m;
                    menus[i].sumCount++;
                    break;

                }
            }
        }
    }
    public static Menus getMenus(int mid,Menus[]menus){
        for (int i = 0; i <menus.length ; i++) {
            if(menus[i]!=null&&menus[i].id==mid){
                Menus menus1=new Menus();
                menus1.id=menus[i].id;
                menus1.mName=menus[i].mName;
                menus1.mPrice=menus[i].mPrice;
                menus1.count=menus[i].count;
                return menus1;
            }
        }
        return null;
    }
    public static boolean checkcatmenus(int mid,Menus[]menus){
        for (int i = 0; i <menus.length ; i++) {
            if(menus[i]!=null&&menus[i].id==mid){
                return true;

            }
        }
        return false;
    }
    public static boolean checkmenus(int mid,Menus[]menus){
        for (int i = 0; i <menus.length ; i++) {
            if(menus[i]!=null&&menus[i].id==mid){
                return true;

            }
        }
        return false;
    }
    public static void showmenus(Menus []menus){
        System.out.println("编号\t\t\t菜名\t\t\t价格\t\t\t库存");
        for (int i = 0; i <menus.length ; i++) {
            if(menus[i]!=null){
                System.out.println(menus[i].id+"\t\t\t"+menus[i].mName+"\t\t\t"+menus[i].mPrice+"\t\t\t"+menus[i].count);
            }
        }
    }
    public static boolean login(String name,String password,User[]users){
        for (int i = 0; i <users.length; i++) {
            if(users[i]!=null&&users[i].name.equals(name)&&users[i].password.equals(password)){
                return true;
            }
        }
        return false;
    }
    public static boolean adduser(User user,User[]users){
        for (int i = 0; i <users.length ; i++) {
            if(users[i]==null){
                users[i]=user;
                return true;
            }
        }
        return false;
    }
    public static boolean checkname(String name,User[]users){
        for (int i = 0; i <users.length; i++) {
            if(users[i]!=null&&users[i].name.equals(name)){
                return false;
            }
        }
       return true;
    }













}
