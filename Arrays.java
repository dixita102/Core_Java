class Arrays
{
    public static void main(String[] args) 
    {
        //  syntax of array : dataType[] arrayName = new dataType[size];

        int[] gabru = new int[5];
        gabru[0] = 10;
        gabru[1] = 20;
        gabru[2] = 30;
        gabru[3] = 40;
        gabru[4] = 50;

        // print array elements
        for(int i=0; i<gabru.length; i++) 
        {
            System.out.println(gabru[i]);
        }
    }
}