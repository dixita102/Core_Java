class StaticNest
{
    int x =1;

    void OuterDisplay()
    {
        System.out.println("This is the Outer class");
    }

    static class Inner
    //class Inner
    {
        int y =2;

        static void InnerDisplay()
        {
            System.out.println("This is the Inner class");
        }
    }
    
    public static void main(String args[])
    {
        StaticNest sn = new StaticNest();
        sn.OuterDisplay();

        //StaticNest.Inner in = new StaticNest.Inner();
        //in.InnerDisplay();

        Inner.InnerDisplay();


    }
}