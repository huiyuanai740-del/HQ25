package com.MethodDemo;
//带返回值方法的定义和调用
//方法的返回值其实就是方法的最终结果
//如果在调用处要根据方法的结果，去编写另外一段代码逻辑
//为了在调用处拿到方法产生的结果，就需要定义带有返回值的方法

//public static 返回值类型 方法名(参数){
//     方法体；
//     return 返回值；
//     }
//直接调用 方法名(实参)'
//赋值调用 整数类型 变量名=方法名(实参);
//输出调用  System.out.println(方法名(实参));
public class MethodDemo3 {
    public static void main(String[] args) {
        ag("李四","包子");
    }
    public static void ag(String name,String food){
        System.out.println("我吃饱了，吃的是"+food+"我是"+name);

    }
}
