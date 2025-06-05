package com.important;

import java.util.Scanner;

 class d  {
    public static void main(String[] args) {
        //完成注册,登录
        /*业务：
         * 1：可以注册多个人
         * 2：需要验证用户名是否重复，如果重复，不能注册。
         *       1)怎么验证，2)注册用户放在数组中空的位置
         * 3：并用注册用户完成登录
         * */
        //存储用户的容器
        User[] users = new  User[5];

        boolean isFlag=true;
        while (isFlag){
            System.out.println("请选择您的操作：1：注册，2：登录，3：退出");
            Scanner scanner = new Scanner(System.in);
            int i = scanner.nextInt();
            switch (i){
                case 1:
                    boolean isK=true;
                    while (isK){
                        //注册;
                        //1:t提示用户注册
                        System.out.println("--开始注册--");
                        System.out.println("请输入用户名：");
                        String name = scanner.next();
                        System.out.println("请输入密码：");
                        String password = scanner.next();

                        //封装用户
                        User user = new User();
                        user.name=name;
                        user.password=password;

                        //2：验证用户名是否存在, false,true---->方法（带返回值，带参）
                        boolean b = checkName(name, users);
                        if(b){
                            //3：存用户---->方法（带返回值，带参）
                            boolean b1 = addUser(user, users);
                            if(b1){
                                System.out.println("注册成功...");
                                System.out.println("是否需要继续注册？（是，否）");
                                String next = scanner.next();
                                if(next.equals("否")){
                                    isK=false;
                                    System.out.println("退出注册...");
                                }
                            }else {
                                System.out.println("用已经满了，不能注册");
                            }

                        }else {
                            System.out.println("用户名已存在");
                        }
                    }
                    break;
                case 2:
                    //登录:
                    System.out.println("--开始登录--");
                    System.out.println("请输入用户名：");
                    String name = scanner.next();
                    System.out.println("请输入密码：");
                    String password = scanner.next();
                    boolean login = login( name, password , users);
                    if(login){
                        System.out.println("登录成功！");
                    }else {
                        System.out.println("登录失败！");
                    }
                    break;
                case 3:
                    isFlag=false;
                    break;
            }
        }

    }

    //登录
    public static boolean login(String name,String password,User[] users){
        for (int i = 0; i <users.length ; i++) {
            if(users[i] !=null && users[i].name.equals(name) &&users[i].password.equals(password)){
                return  true;
            }
        }
        return false;
    }

    //存储用户
    public static boolean addUser(User user,User[] users){
        for (int i = 0; i <users.length ; i++) {
            if(users[i] ==null){
                users[i]=user;
                return  true;
            }
        }
        return false;
    }

    //验证用户名是否存在
    public static boolean checkName(String name,User[] users){
        for (int i = 0; i <users.length ; i++) {
               if(users[i] !=null && users[i].name.equals(name)){
                   return  false;
               }
        }
        return true;
    }

}
