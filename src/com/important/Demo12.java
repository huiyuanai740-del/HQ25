package com.important;

import sun.security.rsa.RSASignature;

import java.util.Scanner;

public class Demo12 {
    public static void main(String[] args) {
        User[]users=new User[5];
        Menus[]menus=new Menus[5];
        CatMenus catMenus=new CatMenus();
        Menus menus1=new Menus();//单个菜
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

        Scanner scanner=new Scanner(System.in);
        System.out.println("欢迎来到点餐系统！");
        boolean isok=true;
        while (isok) {
            System.out.println("请选择你要的操作：1注册 2登入 3退出");
            int i=scanner.nextInt();
            switch (i){
                case 1:
                    boolean isflag=true;
                    while (isflag) {
                        System.out.println("欢迎来到注册界面！");
                        System.out.println("请输入用户名：");
                        String name = scanner.next();
                        System.out.println("请输入密码：");
                        String password = scanner.next();
                        User user = new User();
                        user.name = name;
                        user.password = password;
                        boolean b = checkname(users,name);
                        if (b) {
                            boolean b1 = adduser(users,user);
                            if (b1) {
                                System.out.println("注册成功！");
                                System.out.println("是否继续注册（是/否）");
                                String next=scanner.next();
                                if(next.equals("否")){
                                    isflag=false;
                                    System.out.println("退出注册！");
                                }
                            } else {
                                System.out.println("注册空间已满！");
                            }

                        } else {
                            System.out.println("用户名重复 注册失败！");
                        }
                    }
                    break;
                case 2:
                    System.out.println("欢迎来到登入界面！");
                    System.out.println("请输入用户名：");
                    String name = scanner.next();
                    System.out.println("请输入密码：");
                    String password = scanner.next();
                    boolean b2=login(users,name,password);
                    if(b2){
                        System.out.println("登入成功！");
                        boolean isk=true;
                        while (isk) {
                            System.out.println("请选择你要的操作：1点餐，2：打印餐袋，3:付款，4：查看订单，5：评价，6：退出");
                            int i1=scanner.nextInt();
                            switch (i1){
                                case 1:
                                    boolean b1=true;
                                    while (b1) {
                                        showmenus(menus);
                                        System.out.println("请选择你要的菜品：");
                                        int mid=scanner.nextInt();
                                        boolean b3=checkmenus(menus,mid);
                                            if(b3){
                                                Menus men=getmenus(menus,mid);
                                                if(men!=null){
                                                    boolean b4=checkcatmenus(catMenus.menus,mid);
                                                    if(b4){
                                                        addcatmenus(0,catMenus.menus,men);
                                                        System.out.println("储存老菜！");
                                                    }else {
                                                        addcatmenus(1,catMenus.menus,men);
                                                        System.out.println("储存新菜！");
                                                    }
                                                    System.out.println("是否继续点菜？");
                                                    String next=scanner.next();
                                                    if(next.equals("否")){
                                                        b1=false;
                                                    }

                                                }else {
                                                    System.out.println("获取菜品失败！");
                                                }
                                            }else {
                                                System.out.println("没有当前菜品！");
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
                                    isk=false;
                                    break;
                            }
                        }
                    }else {
                        System.out.println("登入失败！");
                    }

                    break;
                case 3:
                    break;
            }
        }
    }
    public static void showcatmenus(Menus[]menus){
        System.out.println("编号\t\t\t菜名\t\t\t价格\t\t\t数量");
        for (int i = 0; i <menus.length ; i++) {
            if(menus[i]!=null){
                System.out.println(menus[i].id+"\t\t\t"+menus[i].mName+"\t\t\t"+menus[i].mPrice+"\t\t\t"+menus[i].sumCount);
                System.out.println("总价为"+menus[i].sumCount*menus[i].mPrice);
            }}
    }
    public static void addcatmenus(int type,Menus []menus,Menus men){
        if(type==0){
            for (int i = 0; i <menus.length ; i++) {
                if(menus[i]!=null&&menus[i].id==men.id){
                    menus[i].sumCount++;
                }
            }
        }else {
            for (int i = 0; i <menus.length ; i++) {
                if(menus[i]!=null&&menus[i].id==men.id){
                    menus[i]=men;
                    menus[i].sumCount++;
                    break;
                }
            }

        }

    }
    public  static Menus getmenus(Menus[]menus,int mid){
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
    public static boolean checkcatmenus(Menus[]menus,int mid){
        for (int i = 0; i <menus.length ; i++) {
            if(menus[i]!=null&&menus[i].id==mid){
                return true;
            }
        }
        return false;
    }

    public static boolean checkmenus(Menus[]menus,int mid){
        for (int i = 0; i <menus.length ; i++) {
            if(menus[i]!=null&&menus[i].id==mid){
                return true;
            }
        }
        return false;
    }
    public static void showmenus(Menus[]menus){
        System.out.println("编号\t\t\t菜名\t\t\t价格\t\t\t库存");
        for (int i = 0; i <menus.length ; i++) {
            if(menus[i]!=null){
                System.out.println(menus[i].id+"\t\t\t"+menus[i].mName+"\t\t\t"+menus[i].mPrice+"\t\t\t"+menus[i].count+"\t\t\t");
            }

        }
    }
  public static boolean checkname(User[] users,String name){
    for (int i = 0; i <users.length ; i++) {
        if(users[i]!=null&&users[i].name.equals(name)){
            return false;
        }
    }
        return true;
}
    public static boolean adduser(User[] users,User user){
        for (int i = 0; i <users.length ; i++) {
            if(users[i]==null){
                users[i]=user;
                return true;
            }
        }
        return false;
    }
    public static boolean login(User[] users,String name,String password){
        for (int i = 0; i <users.length ; i++) {
            if(users[i]!=null&&users[i].name.equals(name)&&users[i].password.equals(password)){
                return true;
            }
        }
        return false;
    }
}
