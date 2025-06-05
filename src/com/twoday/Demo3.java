package com.twoday;
import java.util.Scanner;
public class Demo3 {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("是否跑进10秒呢？ (是/否)");
        String isok=input.next();
        //第一个if条件
        if (isok.equals("是")){
            System.out.println("请输入你的性别：（男/女）");
            String sex =input.next();
            //二次if条件嵌套
            if(sex.equals("男")){
                System.out.println("欢迎来到男子跑步决赛现场");
            }else{
                System.out.println("欢迎来到女子决赛现场");
            }
        }
        //第一个if的结束else
        else{
            System.out.println("你被淘汰了");
        }
    }
}
