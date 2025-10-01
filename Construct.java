class Example
{
    private int x,y;

    Example()   //Default constructor
    {
        x = 5;
        y = 6;
        System.out.println("Hello Gabru");
    }

    Example(int p, int q)   //parametrized construtor
    {
        x=p;
        y=q;
    }

    void display()
    {
        System.out.println(x);
        System.out.println(y);
    }
}

class Construct
{
    public static void main(String args[])
    {
        Example e1= new Example();
        Example e2= new Example(9,10);
        Example e3= new Example(18,79);
        
        e1.display();
        e2.display();
        e3.display();
    }
}