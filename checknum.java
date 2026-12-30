import java.util.*;

public class checknum{
    void main()
    {
        IO.println("Enter the number: ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if(num > 0)
        {
            IO.println(num +" is positive" );
        }
        else if(num < 0)
        {
            IO.println(num +" is negative");
        }
        else{
            IO.println(num +" is Zero");
        }
    }
}