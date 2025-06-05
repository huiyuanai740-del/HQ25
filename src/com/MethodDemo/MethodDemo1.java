package com.MethodDemo;
//方法的定义 把代码打包在一起
//public static 返回类型值 方法名(参数){
//    方法体；
//        return 返回值；
//        }
//方法的调用 方法调用后不能直接运行 需要手动调用才能执行

//最简单的方法定义和调用

//定义 public static void 方法名(){
//    方法体;
//        }
//调用  方法名();

//简单的方法定义求和
public class MethodDemo1 {
    public static void main(String[] args) {
        getSum();

    }
    public static void getSum() {
        int num1 = 10;
        int num2 = 20;
        int result = num1 + num2;
        System.out.println(result);

    }

}
