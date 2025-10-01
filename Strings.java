class Strings
{
    public static void main(String args[])
    {
        String s1 = "Hello";
        String s = "Java Programming";
        

        System.out.println(s.length());
        System.out.println(s.toUpperCase());   
        System.out.println(s.toLowerCase());   
        System.out.println(s.charAt(2));       
        System.out.println(s.substring(5));    
        System.out.println(s.contains("Java"));

        System.out.println(s1.concat(s));
    }
}