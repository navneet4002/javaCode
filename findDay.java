import java.util.*;
public class findDay{
    void main()
    {
        IO.println("Enter the number from 1-7");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if(num < 1 || num > 7)
        IO.print("invalid number");
        else{
            switch(num)
            {
                case 1: 
                    IO.println("Monday");
                    break;
                case 2: 
                    IO.println("Tuesday");
                    break;
                case 3: 
                    IO.println("Wednesday");
                    break;
                case 4: 
                    IO.println("Thursday");
                    break;
                case 5: 
                    IO.println("Friday");
                    break;
                case 6: 
                    IO.println("Saturday");
                    break;
                case 7: 
                    IO.println("Sunday"); 
                    break;
                default :
                    IO.println("invalid number");
                    break;
            }
        }
    }
}