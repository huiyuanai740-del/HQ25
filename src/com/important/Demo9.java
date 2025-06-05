package com.important;

import java.util.Scanner;
import java.util.concurrent.Callable;

public class Demo9 {
    public static void main(String[] args) {
        User[]users=new User[5];
        Menus[]menus=new  Menus[5];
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

//    将新定义的menus类储存在数组中
        menus[0] = menus1;
        menus[1] = menus2;
        menus[2] = menus3;

        Scanner scanner=new Scanner(System.in);
        System.out.println("欢迎来到点餐系统：");
        boolean isok=true;
        while (isok){
            System.out.println("请选择你要的操作 1注册 2登入 3退出");
            int i=scanner.nextInt();
            switch (i){
                case 1:
                   boolean isf=true;
                   while (isf){
                       System.out.println("欢迎来到注册界面！");
                       System.out.println("请输入用户名");
                       String name=scanner.next();
                       System.out.println("请输入密码：");
                       String password=scanner.next();

                       User user=new User();
                       user.name=name;
                       user.password=password;

                       boolean b1=checkname(name,users);
                       if(b1){
                        boolean b2=adduser(user,users);
                        if(b2){
                            System.out.println("注册成功");
                            System.out.println("是否继续注册");
                            String next=scanner.next();
                            if(next.equals("否")){
                                isf=false;
                                System.out.println("退出注册界面");
                            }

                        }else {
                            System.out.println("注册空间已经满了");
                        }

                       }else {
                           System.out.println("用户名已经重复了");
                       }

                   }

                    break;
                case 2:
                    System.out.println("欢迎来到登入界面");
                    System.out.println("请输入用户名：");
                    String name=scanner.next();
                    System.out.println("请输入密码：");
                    String password=scanner.next();
                    boolean b3=login(name,password,users);
                    if(b3){
                        System.out.println("登入成功！");
                        boolean b4=true;
                        while (b4){
                            System.out.println("请选择你要的操作：1：点餐，2：打印餐袋，3:付款，4：查看订单，5：评价，6：退出");
                            int i1=scanner.nextInt();
                            switch (i1){
                                case 1:
                                    boolean isk=true;
                                    while (isk) {
                                        showmenus(menus);
                                        System.out.println("请选择你要的菜品");
                                        int mid=scanner.nextInt();
                                        boolean b2=checkmenus(mid,menus);
                                        if(b2){
                                            //把菜从菜单取出来
                                           Menus men =getmenus(mid,menus);
                                           if(men!=null){
                                               boolean b5=checkcatmenus(mid,catMenus.menus);
                                               if(b5){
                                                   addcatmenus(men,catMenus.menus,0);
                                                   System.out.println("储存的是老菜");
                                               }else {
                                                   addcatmenus(men,catMenus.menus,1);
                                                   System.out.println("储存的是新菜");
                                               }
                                               System.out.println("是否继续点餐：");
                                               String next=scanner.next();
                                               if(next.equals("否")){
                                                   System.out.println("退出点餐功能");
                                                   isk=false;
                                               }else {

                                               }

                                           }else {
                                               System.out.println("获取菜品失败");
                                            }
                                        }else {
                                            System.out.println("菜单中找不到当前菜品");
                                        }
                                    }
                                    break;
                                case 2:
                                    System.out.println("打印餐袋");
                                    showcatmenus(catMenus.menus);
                                    break;
                                case 3:

                                    System.out.println("欢迎来到支付界面");
                                    System.out.println("这是你总共点的菜品");
                                    showcatmenus(catMenus.menus);
                                    if(catMenus.menus[i]==null){
                                        System.out.println("付款成功！！");
                                    }else {
                                        menusprice(catMenus,menus);
                                    }

                                    break;
                                case 4:
                                    break;
                                case 5:
                                    break;
                                case 6:
                                    b4=false;
                                    break;
                            }
                        }
                    }else {
                        System.out.println("登入失败！");
                    }
                    break;
                case 3:
                    isok=false;
                    System.out.println("退出点餐系统！");
                    break;
            }

        }
    }
    public static void menusprice(CatMenus catMenus,Menus[]menus){
        for (int i = 0; i <catMenus.menus.length ; i++) {
            if(catMenus.menus[i]!=null){

                catMenus.menus[i].sumCount--;

            }
        }
    }
    public static  void showcatmenus(Menus[]menus){
        System.out.println("编号\t\t\t菜名\t\t\t价格\t\t\t数量");
        for (int i = 0; i <menus.length ; i++) {
            if(menus[i]!=null){
                System.out.println(menus[i].id+"\t\t\t"+menus[i].mName+"\t\t\t"+menus[i].mPrice+"\t\t\t"+menus[i].sumCount+"\t\t\t");
                System.out.println("总价为"+menus[i].sumCount*menus[i].mPrice);
            }
        }
    }
    public static void addcatmenus(Menus men,Menus[]menus,int type){
        if(type==0){
            for (int i = 0; i <menus.length ; i++) {
                if(menus[i]!=null&&menus[i].id==men.id){
                    menus[i].sumCount++;
                }
            }
        }else {
            for (int i = 0; i <menus.length ; i++) {
                if(menus[i]==null){
                    menus[i]=men;
                    menus[i].sumCount++;
                    break;
                }

            }
        }
    }
    public static Menus getmenus(int mid,Menus[]menus){
        for (int i = 0; i <menus.length ; i++) {
            if(menus[i]!=null&&menus[i].id==mid){
                Menus menus1=new Menus();
                menus1.id=menus[i].id;
                menus1.mPrice=menus[i].mPrice;
                menus1.mName=menus[i].mName;
                menus1.count=menus[i].count;
                return menus1;
            }
        }
        return null;
    }

    public  static boolean checkcatmenus(int mid,Menus[]menus){
        for (int i = 0; i <menus.length ; i++) {
            if(menus[i]!=null&&menus[i].id==mid){
                return true;
            }
        }
        return false;
    }
    public  static boolean checkmenus(int mid,Menus[]menus){
        for (int i = 0; i <menus.length ; i++) {
            if(menus[i]!=null&&menus[i].id==mid){
                return true;
            }

        }
        return false;
    }

    public static  void showmenus(Menus[]menus){
        System.out.println("编号\t\t\t菜名\t\t\t价格\t\t\t库存");
        for (int i = 0; i <menus.length ; i++) {
            if(menus[i]!=null){
                System.out.println(menus[i].id+"\t\t\t"+menus[i].mName+"\t\t\t"+menus[i].mPrice+"\t\t\t"+menus[i].count+"\t\t\t");
            }
        }
    }

    public static boolean checkname(String name, User[] users) {
        for (int i = 0; i < users.length; i++) {
            if (users[i] != null && users[i].name.equals(name)) {
                return false;
            }
        }

        return true;

    }
    //外面输入的值赋给数组
    public static boolean adduser(User user,User[]users){
        for (int i = 0; i <users.length ; i++) {
            if (users[i] == null ) {
               users[i]=user;
               return true;
            }
        }
        return false;
    }

    public static boolean login(String name,String passsword,User[]users){
        for (int i = 0; i <users.length ; i++) {
            if (users[i] != null && users[i].name.equals(name)&&users[i].password.equals(passsword)) {
                return true;
            }
        }
        return false;
    }
}
