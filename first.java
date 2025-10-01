/*  
//SIMPLE CODE
public class first{
public static void main(String[] args)
{
    System.out.println("hello world");
    int x,y;
    x=5;
    y=3;
    System.out.println(x+y);
    System.out.println(x+" "+y);
    System.out.println(x);
    float z;
    z=6.6f;
    double w;
    w=779.766;
    System.out.println(z+" "+w);
}
}
*/

//STATIC MEMBER
public class first{
    class Second{
    public static void fun2()
    {
        System.out.println("Good Morning");
    }
    }
    public static void fun1()
    {
        System.out.println("Gabru");
    }
    public static void main(String []args)
    {
        System.out.println("Hello");
        fun1();
        Second.fun2(); //here we are writing class name because if there are more classes it becomes easy to understand
    }
}