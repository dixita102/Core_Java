
class ExcepHand
{
    public static void main(String args[])
    {
        int x = 5;
        int y = 0;

        String s1 = null;

        System.out.println(s1);
        
        /*
        System.out.println("A");

        System.out.println(s1.length());    //  exception occured
        
        //System.out.println(x/y);  //  exception occured

        System.out.println("B");
    
        */

       try 
        {
            System.out.println(x/y);
            
        } 
        catch (Exception a1)  //a1 to catch the exception
        {
            System.out.println(a1.getMessage());
            
        }

        try
        {
            System.out.println(s1.length());
        }

        catch (Exception n1) 
        {
            System.out.println(n1.getMessage());
        }
        

        finally
        {
            System.out.println("Bye");
        }
        

    }
}