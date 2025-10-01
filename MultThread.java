//two ways of implementing MultiThreading

//  1.using Ruunable interface

/*
class Process1 implements Runnable
{
    public void run()
    {
        int i;
        for (i=1; i<=10; i++)
        {
            System.out.println("p1:" +i);
        }
    }
}

class Process2 implements Runnable
{
    public void run()
    {
         int i;
        for (i=1; i<=10; i++)
        {
            System.out.println("p2:" +i);
        }
    }
}

class MultThread
{
    public static void main(String args[])
    {
        Process1 p1 = new Process1();
        Process2 p2 = new Process2();

        Thread t1 = new Thread(p1);   // Thread is predefined class in java ,thread class object is made
        Thread t2 = new Thread(p2);

        t1.start(); //to start
        t2.start();


    }
}
*/

//  2.using Thread class

class Process1 extends Thread   //its builty-in class
{
    public void run()
    {
         int i;
        for (i=1; i<=10; i++)
        {
            System.out.println("p2:" +i);
        }
    }
}

class Process2 extends Thread
{
     public void run()
    {
         int i;
        for (i=1; i<=10; i++)
        {
            System.out.println("p2:" +i);
        }
    }
}

class MultThread
{
    public static void main(String args[])
    {
        Process1 p1 = new Process1();
        Process2 p2 = new Process2();

        p1.start();
        p2.start();


    }
}

