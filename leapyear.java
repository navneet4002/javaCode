import java.util.*;
public class leapyear{
    void main(){
        IO.println("Enter the year");
        Scanner sc = new Scanner(System.in);
        int year = sc.nextInt();
        if (year % 4 == 0){
            IO.println(year +" is leap year");
        }
        else{
            IO.println(year +" is not a leap year");
        }
    }
}