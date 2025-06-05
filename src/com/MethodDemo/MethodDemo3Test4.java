package com.MethodDemo;
//定义方法用遍历数组
public class MethodDemo3Test4 {
    //1，我要干嘛？遍历数组 方法体
    //2.需要什么才能完成？数组 形参
    //3.方法的调用处是否需要继续使用结果？ 不用返回值
    public static void main(String[] args) {
        int[]arr={11,22,33,44};//定义数组
        array(arr);//传递数组给定义的方法中用于遍历

    }

    public static void array(int []arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);

        }


    }
}
