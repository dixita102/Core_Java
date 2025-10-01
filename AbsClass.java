abstract class Bank
{
    int x;  //instance member variable or object member variable
    int y;

    void fun1() //not abstract because if class is abstract then it is not necessary that the method should be abstract
    {
        System.out.println("Welcome to the Bank");
    }

    abstract void roi();    //abstract

    Bank()  //parent constructor it will run first beacause its parents constructor
    {
        //x = 5;
        System.out.println("Parents Constructor");
    }
}



class SA extends Bank
{
    void roi() //we have override the fun1() so that its object would be created
    {
        System.out.println("roi applied");
    }

    SA()    //CHILD CONSTRUCTOR
    {
         System.out.println("Child Contructor");
    }

    
}


class AbsClass
{
    public static void main(String[] args) 
    {
        SA sa = new SA();
        sa.fun1();
        //sa.roi();  
        
       
    }
}