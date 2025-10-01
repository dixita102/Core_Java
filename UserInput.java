import java.util.Scanner;   //here we imported Scanner class to read the input from the user

class UserInput
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);    //created sacnner class object
    
        System.out.println("Enter your name : ");
        String name = sc.nextLine();

        System.out.println("Enter your age : ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter your Position : ");
        String Position = sc.nextLine();

        System.out.println("Enter your Salary : ");
        double Salary = sc.nextDouble();

        System.out.println("\nDetails Entered:");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Position: " + Position);
        System.out.println("Salary: " + Salary);

        sc.close(); //close sacnner class
    }
}