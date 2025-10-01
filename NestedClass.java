class NestedClass   //  outer class
{
    int x =10;     //   member of outer class

    class InnerClass    //  inner class
    {
        int y =20;  //  member of inner class

        public void innerDisplay()
        {
            System.out.println("Outer class x = " + x);  //  inner class can easily or directly access the members of outer class
            System.out.println("inner class y = "+ y);
        }
    }

    public void outerDisplay()
    {
        InnerClass in = new InnerClass();   // created object of inner class
        in.innerDisplay();
        System.out.println("From outer class : x = " + x);
    }

    
    public static void main(String args[])
    {
        
        NestedClass ns = new NestedClass();
        ns.outerDisplay();
        


    }
}