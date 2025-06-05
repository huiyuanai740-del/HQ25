package com.arrayDemo;

public class arrayDemo1 {
    public static void main(String[] args) {
        //求最值
        double []arr=new double[]{66,52,43,90};
        double max=arr[0];
        for (int i = 1; i < arr.length; i++) {
            if(arr[i]>max){
               max=arr[i];
               System.out.println(arr[i]);
            }

        }

    }

}
