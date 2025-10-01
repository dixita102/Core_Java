interface Samsung
{
    int x = 5;  //public-static-final

    void setMic();    //by default public-abstract
}


interface Iphone
{
    int x=10;
    void setMic();  //by default abstract
}

class Vivo implements Samsung   
{
    public void setMic()
    {
        System.out.println("Mic Set Successfully");
    }
}

/*
interface Vivo extends Samsung 
{

}
*/


class InterF
{
    public static void main(String args[])
    {
        System.out.println(Samsung.x);
        Vivo v1 = new Vivo();
        v1.setMic();
    }
}