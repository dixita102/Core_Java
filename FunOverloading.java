class Example
{
    void fun1()
    {
        System.out.println("Function 1 is executed");
    }   

    void fun1(int x)
    {
        System.out.println("Function 1 is executed with one parameter");
    }

    void fun1(int p, int q)
    {
        System.out.println("Function 1 is executed with two parameter");
    }

}


class Example5 extends Example
{
    void fun1(int k ,int l, int m)
    {
        System.out.println("Function 1 is executed with three parameter");
    }
}


class FunOverloading
{
    public static void main(String args[])
    {
    Example e1 = new Example();
    e1.fun1();
    e1.fun1(5);
    e1.fun1(10, 20);

    Example5 e5 = new Example5();
    e5.fun1(100, 200, 300);


    }

}