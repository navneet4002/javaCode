import java.util.*;
public class inputnav{
    void main()
    {
        IO.println("Taking input from user");
        IO.println("Enter the age of Student:");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        IO.println("The entered age is :" + num);

        IO.println("Enter the name:");
        Scanner scn = new Scanner(System.in);
        String name = scn.next();
        IO.println("The entered name is " + name);
    }
}