class ExcepHand2
{
    public static void main(String args[])
    {
        int cb;
        int wb;

        cb = 5000;
        wb = 3000;

        try
        {
            if(cb>= wb)
            {
                cb = (cb - wb);
            
                System.out.println("Transaction Successfull");
                System.out.println("Current balance is : " + cb);
            }

            else
            {
                throw new Exception("Insufficient Balance");
            }
        }

        catch(Exception a1)
        {
            System.out.println(a1.getMessage());
            System.out.println("Current balance is : " + cb);
        }


    }
}