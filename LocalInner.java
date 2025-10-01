class LocalInner
{
    int x = 10 ;

    void OuterDisplay()
    {
        System.out.println("This is Outer class method");

        class Inner     //here Inner class is noly visible inside the method outerdisplay , So we cannot create inner class object directly in main
        {
            int y = 20;

            void InnerDisplay()
            {
                System.out.println("This is inner class method");
            }
        }

        Inner i = new Inner();  //we will create inner class object inside the outer class method
        i.InnerDisplay();
    }

   
    public static void main(String args[])
    {
        LocalInner li = new LocalInner(); 
        li.OuterDisplay();  //this will also call inner class
    }
}