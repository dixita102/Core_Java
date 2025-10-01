class Car
{
    int engine;
    int brake;
    int steering;
    int gear;
    

    void shiftgear()
    {
        System.out.println("Gear Shifted Successfully");
    }

    void setSpeed()
    {
        System.out.println("Speed Set Successfully");
    }

}



class Sportscar extends Car 
{
    int abs;
    int airbag;
    int setGPS;

    void setGPS()
    {
        System.out.println("GPS Set Successfully");
    }

    void setMaxSpeed()
    {
        System.out.println("Max Speed Set Successfully");
    }
}

class Bike extends Sportscar
{
    int clutch;
    int starter;
    int kick;

    void setClutch()
    {
        System.out.println("Clutch set successfully");
    }
}


class Inherit
{
    public static void main(String []args)
    {
        Sportscar s1 = new Sportscar();
        s1.shiftgear();
        s1.setSpeed();
        s1.setGPS();
        s1.setMaxSpeed();

        Bike b1 = new Bike();
        b1.setSpeed();
        b1.setClutch();
        b1.setMaxSpeed();


    }
}