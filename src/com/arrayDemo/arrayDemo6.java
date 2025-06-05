package com.arrayDemo;

public class arrayDemo6 {
    public static void main(String[] args) {
        Person  person=new Person();
        person.age=12;
        person.name="zs";
        person.password=123;

        Person  person1=new Person();
        person1.age=13;
        person1.name="lisi";
        person1.password=123;

        Person[]users=new Person[2];//定义数组
        users[0]=person;//向数组中输入变量值 这两个变量值已经根据类定义了
        users[1]=person1;
        for (int i = 0; i < users.length; i++) {
            System.out.println(users[i].age+","+users[i].password+","+users[i].name);

        }


    }
}
