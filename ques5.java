import java.util.*;
public class ques5 {
    public static void main(String [] args)
    {
        int age;
        System.out.println("check whether the person is adult or not!!");
        System.out.println("Enter the age : ");
        Scanner sc = new Scanner(System.in);
        age = sc.nextInt();
        if (age >=18)
        {
            System.out.println("Person is adult");

        }
        else 
        {
            System.out.println("Person is not adult");
        }

    }
    
}
