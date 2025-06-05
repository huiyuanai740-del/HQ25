package com.threeday;
import com.arrayDemo.Person;
import com.threeday.User;

import java.util.Scanner;
public class Demo6 {

    public static void main(String[] args) {
        //把新建的User类对象的引用
        //赋值给类型为User类的引用变量user
        //它可以指向User类的对象
        //之后就可以通过引用变量user来操作User类对象
        //后面赋值给前面 通过前面来操控后面
        //新User--前面的User类中的----user
        //user 遥控器 不是电视 但能操控电视
        //new User类似实际的电视 存储在内存中
        //= 将遥控器(变量)和电视(对象)绑定 通过遥控器控制电视
        //通过user变量来控制User对象
        //将新创建的 `User` 对象的内存地址（引用）赋给变量 `user`
        //现在`user` 指向这个新对象，可以通过 `user.方法名()` 或 `user.属性名` 访问对象的成员
        //后面的User是新建的类 不是在内部的
        //左边相当于int age
        User []users=new User[3];



        User user=new User();//左边是确定类型为User名称为user的变量
        Scanner input = new Scanner(System.in);
        System.out.println("*****欢迎来到HQ25点餐系统*****");
        boolean isok=true;
        while(isok){

        System.out.println("请选择你需要的操作：1登入 2注册 3退出");
        int name = input.nextInt();
        switch (name){
            case 1:
                System.out.println("****欢迎来到登入界面****");
                System.out.println("请输入用户名：");
                String uName=input.next();
                System.out.println("请输入密码：");
                String uPassword=input.next();
                //通过 user.属性名 访问对象的成员
                //user.name和user.password已经被从外面输入了数值 储存了起来 通过if语句来筛选
             if(uName.equals("")&&uPassword.equals(user.password)) {
                 System.out.println("登入成功！");
                 System.out.println("请选择你要的操作:1点餐 2打印菜单 3结账 4退款 5评价 6退出");
                 int name1 = input.nextInt();
                 switch (name1) {
                     case 1:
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

                     default:

                 }
             }
             else {
                 System.out.println("用户名或密码错误");
             }
                break;
            case 2:
                while(true) {
                    System.out.println("****欢迎来到注册界面****");
                    System.out.println("请输入用户名：");
                    String userName = input.next();
                    System.out.println("请输入密码：");
                    String userPassword = input.next();
                    //给从用户在控制台输入的字符串值
                    //储存在局部变量userName中后
                    //赋值给user对象的name属性中
                    //外部---userName---user---name储存外部值到自己创建的类中
                    user.name = userName;
                    user.password = userPassword;

//
//                    for (int i = 0; i < user.length; i++) {
//                        if (user.name.equals(users[i])) {
//                            System.out.println("用户名已存在");
//                            break;
//                        }
//                    }
//                    for (int j = 0; j < user.length; j++) {
//                        if (user.name.equals(users[j])) {
//                            System.out.println("用户名已存在");
//                            break;
//                        }
//                    }


                    System.out.print("是否继续注册？（是/否）：");
                    String choice = input.next();
                    if (!choice.equals("是"))
                        break;
                }
                break;

            case 3:
                System.out.println("欢迎再次光临");
                   isok=false;
                break;
            case 4:
                break;




        }
    }
}
}