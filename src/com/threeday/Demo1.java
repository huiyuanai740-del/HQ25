package com.threeday;

public class Demo1 {
    public static void main(String[] args) {
        //for 三要素 1初始化变量 2循环条件 3控制更改循环
        //循环控制变量语句
        //break终止
        //continue 结束本次循环 进入下次循环
       int x=121;
       int num=0;
       int temp=x;
       while(x!=0){
           int ge=x%10;
           x=x/10;
            num=num*10+ge;
       }
       System.out.println(num+x);
       System.out.println(num==temp);



    }
}
