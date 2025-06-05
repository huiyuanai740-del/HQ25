package com.review;
//引用数据类型的值会改变 （改变原来数组的值 生成新的数组 原来数组的值会随新数组的改变而改变）
public class Demo2 {
    public static void main(String[] args) {
        int []ages={12,14};
        //把方法定义后参数里面的改变的数组赋给给另一个新的数组
        int []age1=getAge(ages);
        for (int i = 0; i <age1.length ; i++) {
            Age age2=new Age();

            System.out.println(age2);

        }
        System.out.println("--------");
        //循环打印原来的数组 发现原来的数组随新数组的改变而改变
        for (int i = 0; i <ages.length ; i++) {
            System.out.println(ages[i]);

        }
    }
    //改变原来数组的值 生成新的数组
    public static int []getAge(int[]ages){
        for (int i = 0; i <ages.length ; i++) {
            ages[i]=ages[i]+1;
        }
        return ages;
    }

}
