package com.arrayDemo;
import java.util.Random;
public class arrayDemo4 {
        public static void main(String[] args) {
            //定义数组
            int[] arr = new int[10];
            //生成随机数
            Random input = new Random();
            for(int i = 0; i < arr.length; i++) {
                //每循环一次就生成一个随机数
                int number = input.nextInt(100)+1;
                //把随机数赋值给数组
                arr[i] = number;
            }
            //1求出所有数据的和
            int sum = 0;
            for(int i = 0; i < arr.length; i++){
                sum = sum + arr[i];
            }
            System.out.println(sum);
            //2求出平均值
            int avg = sum / arr.length;
            System.out.println(avg);
            //3求出个数
            int count = 0;
            for(int i = 0; i < arr.length; i++){
                if(arr[i] < avg){
                    count++;
                }
            }
            System.out.println(count);
            for (int i = 0; i < arr.length; i++) {

                System.out.print(arr[i]+" ");
            }



        }


    }

