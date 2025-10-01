interface Greeting
{
    void sayHello();
}


class AnonymousInner
{
    public static void main( String args[])
    {
        Greeting g = new Greeting()// Anonymous inner class implementing Greeting
        {
            public void sayHello()
            {
                System.out.println("Hello from Anonymous Inner Class!");
            }

        };
        g.sayHello();
    }
}