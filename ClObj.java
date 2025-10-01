/*
class A
{
    private int x,y,z,w;
    void fun1(int p,int q)
    {
        
        x =p;
        y =q;
    }
        
        void add()
        {
            z = x + y;
        }

        void sub()
        {
            w = y-x;
        }

        void display() //metyhod to display x and y
        {
            System.out.println(z);
            System.out.println(w);

        }

    
}


class ClObj
{
    public static void main(String []args)
    {
        A a1=new A(); //one object created
        a1.fun1(5,10);
        a1.add();
        a1.sub();
        a1.display();
       
    }
}
*/

class A
{
    private int x,y,z;
    void setData(int p, int q)
    {
        x=p;
        y=q;

    }

    void add()
        {
            z = x + y;
        }
    void display()
    {
        System.out.println(z);
    }
}

class ClObj
{
    public static void main(String []args)
    {
        A a1=new A(); //one object created
        a1.setData(5,10);
        //a1.add();
        a1.display();
       
    }
}