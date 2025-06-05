package com.oneday;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Demo4 {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.println("******欢迎进入HQ25点餐系统******");
        System.out.println("请选择您需要操作:1，登录， 2，注册");
        int i = scanner.nextInt();
        switch (i){
            case 1:
                System.out.println("请输入用户名：");
                String uname = scanner.next();
                System.out.println("请输入密码：");
                String upassword = scanner.next();

                //操作mysql进行认证
                Class.forName("com.mysql.jdbc.Driver");
                String url="jdbc:mysql://localhost:3306/dishsystem";
                Connection connection = DriverManager.getConnection(url, "root", "123456");

                String sql="SELECT * FROM dish_user WHERE uname=? AND upassword=?";
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                preparedStatement.setString(1,uname);
                preparedStatement.setString(2,upassword);
                //结果
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()){
                    String uname1 = resultSet.getString("uname");
                    if(uname1 !=null){
                        System.out.println("登录成功");
                        return;
                    }
                }
                System.out.println("用户名或者密码不对...");
                break;
            case 2:
                System.out.println("请开始注册");
                break;
        }
    }
}


