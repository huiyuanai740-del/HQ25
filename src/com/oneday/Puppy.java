package com.oneday;

public class Puppy{
    private String name;
    public Puppy(String name){
        this.name =name;
        System.out.println("小狗的名字是："+name);}
    public void bark(){
        System.out.println(this.name +"小狗在汪汪叫！");}
    public static void main (String[]args){
        Puppy myPuppy =new Puppy("zyh");
        myPuppy.bark();}
}

