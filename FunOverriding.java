class A
{
    void fun1()
    {
        System.out.println("Parent Function");
    }
}

class B extends A
{
    void fun1()
    {
        System.out.println("Child Function");
    }
}

class FunOverriding
{
    public static void main(String args[])
    {
        A a1 = new A();
        B b1 = new B();

        a1.fun1();
        b1.fun1();

    }
}