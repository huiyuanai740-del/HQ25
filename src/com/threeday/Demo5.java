package com.threeday;

public class Demo5 {
    public static void main(String[] args) {
        User user = new User();
        user.id= 001;//储存数据到之前的属性中
        user.name="lisi";
        user.password="123";
        User user1=new User();
        user1.id = 002;
        user1.name="zs";
        user1.password="1234";
        System.out.println(user.name);
        System.out.println(user1.name);
    }
}