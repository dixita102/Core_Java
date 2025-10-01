class Example1
{
    int x,y;    // x and y are called instance variables here
    /*
    void fun1(int x, int y) // p and q are called local variables here
    {
        //System.out.println("This is function one running");
        this.x = x;  //inside local variables have more priority than instance variable
        this.y = y;
    }
    void display()
    {
        System.out.println(x);
        System.out.println(y);
    }
    */
}   

class Example2 extends Example1
{
    int x,y;
    void fun1(int x, int y)
    {
        super.x = x;    //super keyword is used to acced and save data in the parent variable
        super.y = y;
    }

    void display()
    {
        System.out.println("Childs value of x : " + x);
        System.out.println("Childs value of y : " + y);
        
        System.out.println("Parents value of x : " + super.x);
        System.out.println("Parents value of y : " + super.y);
    }
}

class ThisK
{
    
    public static void main(String args[])
    {
        /*
        Example1 e1 = new Example1();
        
        e1.fun1(10,20);
        e1.display();
        */

       Example2 e2 = new Example2();
       e2.fun1(5,6);
       e2.display();


    }
}