package com.threeday;

public class Demo4 {
    public static void main(String[] args) {
        //检查数组的长度
        int[] intarry = new int[5];
        System.out.println(intarry.length);
        //计算数组
        //增强数组循环   增强for循环 for each
        int[]primes={2,3,4,5};
        for(int t:primes){
            System.out.println(t);
        }
        //创建数组并确定长度 然后用索引赋值
        int[] arry=new int[3];
        arry[2]=3;
        System.out.println(arry[2]);
        //多维数组
        //请提供两个索引 一个用于数组 另一个用于数组中的元素。
        int[][]sample={{1,2,3},{4,5,6}};
        System.out.println(sample[1][1]);
        //


    }
}