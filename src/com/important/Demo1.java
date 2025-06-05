//数组写在main方法里面
//创建引用数据变量的变量名要与下面赋值时使用的变量名一致

package com.important;
import java.util.Scanner;
public class Demo1 {
    //完成注册,登录
    /*业务：
     * 1：可以注册多个人
     * 2：需要验证用户名是否重复，如果重复，不能注册。
     *       1)怎么验证，2)注册用户放在数组中空的位置
     * 3：并用注册用户完成登录
     * */
    //存储用户的容器

    public static void main(String[] args) {
        User[] users = new  User[5];

        boolean isflag=true;
        //循环注册和登入这个两个程序的执行
        while (isflag) {
            System.out.println("请选择你要的操作：1注册 2登入 3退出");
            Scanner scanner = new Scanner(System.in);
            int i = scanner.nextInt();

            switch (i) {
                case 1:
                    boolean isk = true;
                    //循环多次注册的程序 这个循环只在case1里面
                    while (isk){
                    System.out.println("开始注册");
                    System.out.println("请输入用户名：");
                    String name = scanner.next();
                    System.out.println("请输入密码：");
                    String password = scanner.next();

                    //存储数据
                    User user = new User();
                    user.name = name;
                    user.password = password;

                   //验证用户名是否重复
                    boolean b = checkName(name,users);
                    if (b) {
                        //添加用户的数据
                        boolean b1 = addUser(user, users);
                        if (b1) {
                            System.out.println("注册成功.....");
                            System.out.println("是否继续注册（是/否）");
                            String next = scanner.next();
                            //询问是否实行再次注册的操作
                            if (next.equals("否")) {
                                isk = false;
                                System.out.println("退出注册");
                            }
                        //用户添加数据失败的反馈
                        } else {
                            System.out.println("人数已经满了");
                        }
                    //用户重复的反馈
                    } else {
                        System.out.println("用户已存在");
                            }
                    }//第二个循环终止位置
                    break;
                case 2:
                    System.out.println("开始登入");
                    System.out.println("请输入用户名：");
                    String name = scanner.next();
                    System.out.println("请输入密码：");
                    String password = scanner.next();
                    //登入用户的数据 并用登入的方法来验证
                    boolean login=login(name,password,users);
                    //用登入方法中返回的布尔类型的值来判断登入的情况
                    if(login){
                        System.out.println("登入成功");
                    }else{
                        System.out.println("登入失败");
                    }
                    break;
                case 3:
                    //结束第一个循环的位置 并且退出程序
                    isflag=false;
                    break;
            }
        }
    }
    //验证注册用户是否重复
    //先判断数组库中的数据是否为空  再用输入的名字来和数组中的用户来比较是否相等
    public static boolean checkName(String name, User[] users) {
        for (int i = 0; i < users.length; i++) {
            if (users[i] != null && users[i].name.equals(name)) {
                //因为输入的用户名和数组中的重复 所以返回false 来终止注册的操作
                return false;
            }
        }
        //不相等终止循环遍历 返回true 来实现注册的操作 为添加用户数据做铺垫
        return true;
    }
//注册存储用户
//往数组中添加引用数据变量User 把变量名为user的值name和password加进去
    public static boolean addUser(User user,User[] users){
        for (int i = 0; i <users.length ; i++) {
            if(users[i] ==null){
                users[i]=user;
                //当数组为空时 加入用户数据 并且返回true 来实现是否继续注册
                return  true;
            }
        }
        //返回 false 反馈数组中的值已经满了 不能注册
        return false;
    }
    //登入
    //把输入的用户名和密码 和数组中的值来比较
    public static boolean login(String name,String password,User[] users){
        for (int i = 0; i <users.length ; i++) {
            //先是判断数组的空间不能为空 来判断用户名和密码是否与数组的值是否相等
            if(users[i] != null && users[i].name.equals(name)&&users[i].password.equals(password)){
                //相等就完成登入的操作 返回truel来反馈登入成功
                return  true;
            }
        }
        //反之登入失败 返回false
        return false;
    }


}
















