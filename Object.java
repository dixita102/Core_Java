class Demo
{
    static int x; //this can be accessible in other class by wriyting classname.variable
    int y; //to access y and z we need to ctreate object so they can be accessible
    int z;

    void fun1() //instance member function
    {
        System.out.println("Hello ,I am function 1");
    }

}

class Object
{
    public static void main(String []args)
    {
        Demo.x = 10;
        Demo d1= new Demo ();
        Demo d2= new Demo();
        d1.y = 12;
        d2.y = 18;
        d1.z = 15;
        
        d1.x=20;
        d2.x=30;

        System.out.println(Demo.x);
        System.out.println(d2.y);
        System.out.println(d1.z);
        System.out.println(d1.x);


        Demo d3 = new Demo();
        d3.fun1();
        


    }
}