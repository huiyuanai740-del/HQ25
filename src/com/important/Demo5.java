package com.important;

import javafx.css.StyleableProperty;

import java.util.Scanner;

public class Demo5 {
    public static void main(String[] args) {
        User []users=new User[5];
        Menus menus[]=new Menus[5];//菜单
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

        boolean isflag=true;
        while (isflag) {
            System.out.println("请选择你要的操作：1注册 2登入 3退出");
            Scanner scanner=new Scanner(System.in);
            int i=scanner.nextInt();
            switch (i){
                case 1:
                    boolean isk=true;
                    while (isk){
                        System.out.println("欢迎来到注册界面！！");
                        System.out.println("请输入用户名：");
                        String name=scanner.next();
                        System.out.println("请输入密码：");
                        String password=scanner.next();
                        User user=new User();
                        user.name=name;
                        user.password=password;
                        boolean b=checkname(name,users);
                        if(b){
                            boolean b1=adduser(user,users);
                            if(b1){
                                System.out.println("注册成功！！");
                                System.out.println("是否继续注册（是/否）");
                                String next=scanner.next();
                                if(next.equals("否")){
                                    System.out.println("退出注册！！！");
                                    isk=false;
                                }
                            }else {
                                System.out.println("注册空间已经满了！！！");
                            }
                        }else {
                            System.out.println("用户名重复了！！！");
                        }
                    }
                    break;
                case 2:
                    System.out.println("欢迎来到登入界面！！！");
                    System.out.println("请输入用户名：");
                    String name=scanner.next();
                    System.out.println("请输入密码：");
                    String password=scanner.next();
                    boolean b2=login(name,password,users);
                    if(b2){
                        System.out.println("登入成功！！");
                        boolean b3=true;
                        //循环这个操作
                        while (b3){
                            System.out.println("请选择你要的操作：1：点餐，2：打印餐袋，3:付款，4：查看订单，5：评价，6：退出");
                            int i2=scanner.nextInt();
                            switch (i2){
                                case 1:
                                    //循环点餐这个流程
                                  boolean isf=true;
                                  while (isf){
                                      showMenus(menus);
                                      System.out.println("请选择你要的菜品：");
                                      int mid=scanner.nextInt();
                                      //检查菜品是否在菜单中
                                      boolean b4=checkmenus(mid,menus);
                                      if(b4){
                                          //获取菜单中的菜品
                                         Menus men= getmenus(mid,menus);
                                      if(men!=null){
                                          boolean b5=checkcatmenus(mid,catMenus);
                                          if(b5){
                                              addCatmenus(men,catMenus,0);

                                          }else {
                                              addCatmenus(men,catMenus,1);
                                          }

                                      }else {
                                          System.out.println("在菜单中获取不到指定的菜品");
                                      }
                                          }else {
                                          System.out.println("输入错误，找不到当前菜品 请重新输入！！");
                                      }
                                  }
                                    break;
                                case 2:
                                    break;
                                case 3:
                                    break;
                                case 4:
                                    break;
                                case 5:
                                    break;
                                case 6:
                                    b3=false;
                                    break;
                            }
                        }
                    }
                    else{
                        System.out.println("登入失败！！！");
                    }
                    break;
                case  3:
                    isflag=false;
                    System.out.println("退出系统！！！");
                    break;
            }
        }

    }
    public static void addCatmenus(Menus menus,CatMenus catMenus,int type) {
        if (type == 0) {
            for (int i = 0; i < catMenus.menus.length; i++) {
                if (catMenus.menus[i] != null && catMenus.menus[i].id == menus.id) {
                    catMenus.menus[i].sumCount++;
                }
            }

        } else {
            for (int i = 0; i < catMenus.menus.length; i++) {
                if (catMenus.menus[i] == null) {
                    catMenus.menus[i] = menus;
                    catMenus.menus[i].sumCount++;
                }
            }
        }
    }
    //获取菜单中的菜品
    //第一个参数是我们要选的菜的编号
    public static Menus getmenus(int mid,Menus[]menus){
        for (int i = 0; i <menus.length ; i++) {
            if(menus[i]!=null && menus[i].id==mid){
                Menus menus1= new Menus();
                menus1.id=menus[i].id;
                menus1.mName=menus[i].mName;
                menus1.mPrice=menus[i].mPrice;
                return menus1;
            }
        }
        //就是如果没有菜品就返回空值
        return null;
    }
    //检查餐袋的菜是否存在
    //直接用Menus类来判断里面的数组
    //因为Menus类中定义了一个menus的数组 所以可以在类中用数组的变量名来调用数组
    public static boolean checkcatmenus(int mid,CatMenus catMenus){
        for (int i = 0; i <catMenus.menus.length ; i++) {
            if(catMenus.menus[i]!=null&&catMenus.menus[i].id==mid){
                return true;
            }
        }
        return false;
    }
    //检查菜单的菜是否存在
    public static boolean checkmenus(int mid,Menus[]menus){
        for (int i = 0; i <menus.length;  i++) {
            if(menus[i]!=null&&menus[i].id==mid){
                return true;
            }
        }
        return false;
    }
   public static void showMenus(Menus[]menus){
        System.out.println("编号\t\t\t菜名\t\t\t价格\t\t\t库存");
       for (int i = 0; i <menus.length ; i++) {
           if(menus[i]!=null){
               System.out.println(menus[i].id+"\t\t\t"+menus[i].mName+"\t\t\t"+menus[i].mPrice+"\t\t\t"+menus[i].count);
           }
       }

   }



   public  static boolean checkname(String name,User[]users){
       for (int i = 0; i <users.length ; i++) {
           if(users[i]!=null&&users[i].name.equals(name)){
               return false;
           }
       }
        return true;
   }
    public static  boolean adduser(User user,User[]users){
        for (int i = 0; i <users.length ; i++) {
            if(users[i]==null){
                users[i]=user;
                return true;
            }
        }
        return false;
    }
    public static boolean login(String name,String password,User[]users){
        for (int i = 0; i <users.length ; i++) {
            if(users[i]!=null&&users[i].name.equals(name)&&users[i].password.equals(password)){
                return  true;
            }
        }
        return false;
    }
}

