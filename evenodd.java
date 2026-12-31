import java.util.*;

public class evenodd{
    void main(){
        
        Scanner sc = new Scanner(System.in);
        int number;
        int choice;
        int evenSum=0;
        int oddSum=0;
    
        do {
            IO.println("Enter the number : ");
            number = sc.nextInt();

            if(number % 2 ==0 )
            {
                evenSum += number;
            }
            else{
                oddSum += number;
            }
            IO.println("Do you want to continue ? press 1 for yes or 0 for no");
            choice = sc.nextInt();


        }while(choice==1);

        IO.println("Sum of even nos : "+ evenSum);
        IO.println("Sum of odd nos : "+ oddSum);
    }
}
